package com.globant.brainwaves.commons.adapter.impl;


import akka.Done;
import akka.actor.CoordinatedShutdown;
import akka.actor.typed.ActorSystem;
import akka.actor.typed.javadsl.Behaviors;
import akka.kafka.ProducerSettings;
import akka.kafka.javadsl.Producer;
import akka.stream.javadsl.Source;
import com.globant.brainwaves.commons.adapter.KafkaProducer;
import com.globant.brainwaves.commons.model.TopicID;
import com.google.gson.Gson;
import lombok.extern.java.Log;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.util.concurrent.CompletionStage;
import java.util.function.Consumer;

import static akka.actor.typed.javadsl.Adapter.toClassic;

@Component
@Log
@Profile({"default","standalone"})
@ConditionalOnProperty(name="spring.kafka.template.default-topic")
public class StreamKafkaProducer implements KafkaProducer {

    private static transient ProducerSettings<String, String> kafkaProducerSettings;
    private static transient ActorSystem<Void> system;

    @Value("${spring.kafka.template.default-topic}")
    private transient String topic;

    @Value("${spring.kafka.bootstrap-servers}")
    private transient String bootstrapServers;

    private final Gson gson;

    public StreamKafkaProducer(Gson gson) {
        this.gson = gson;
    }

    @PostConstruct
    private void initialize(){

        system = ActorSystem.create(Behaviors.empty(), "kafka-system");
        kafkaProducerSettings =
                ProducerSettings.create(toClassic(system), new StringSerializer(), new StringSerializer())
                        .withBootstrapServers(bootstrapServers);
    }

    private String toJson(Object obj) {
        String json= gson.toJson(obj);
        return json;
    }

    @Override
    public void send(final Object obj){
        send(obj,done -> {
            log.fine("Message sent to broker");
        });
    }

    @Override
    public void send(final Object obj, Consumer<? super Done> action){
            send(TopicID.DEFAULT,obj,action);
    }

    @Override
    public void send(TopicID topicId, Object obj, Consumer<? super Done> action) {
        CompletionStage<Done> completion =
                Source.single(obj)
                        .map(this::toJson) // : String
                        .map(elem ->
                                new ProducerRecord<String,String>(
                                        topicId.toString(), elem) // : Kafka ProducerRecord
                        )
                        .runWith(Producer.plainSink(kafkaProducerSettings), system);

        completion.thenAcceptAsync(action);
    }

    @Override
    public void send(TopicID topicId, String str, Consumer<? super Done> action) {
        CompletionStage<Done> completion =
                Source.single(str)
                        .map(elem ->
                                new ProducerRecord<String,String>(
                                        topicId.toString(), elem) // : Kafka ProducerRecord
                        )
                        .runWith(Producer.plainSink(kafkaProducerSettings), system);

        completion.thenAcceptAsync(action);
    }

    @PreDestroy
    private void destroy(){
        CoordinatedShutdown cs = CoordinatedShutdown.get(system);
        cs.run(CoordinatedShutdown.unknownReason());

    }


}
