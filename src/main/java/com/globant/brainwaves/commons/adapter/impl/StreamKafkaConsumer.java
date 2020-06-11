package com.globant.brainwaves.commons.adapter.impl;


import akka.Done;
import akka.actor.CoordinatedShutdown;
import akka.actor.typed.ActorSystem;
import akka.actor.typed.javadsl.Behaviors;
import akka.japi.function.Function;
import akka.kafka.ConsumerSettings;
import akka.kafka.ProducerSettings;
import akka.kafka.Subscriptions;
import akka.kafka.javadsl.Consumer;
import akka.stream.Materializer;
import akka.stream.javadsl.Sink;
import com.globant.brainwaves.commons.adapter.KafkaConsumer;
import com.globant.brainwaves.commons.adapter.util.OffsetStorage;
import com.google.gson.Gson;
import lombok.extern.java.Log;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.TopicPartition;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.logging.Level;

import static akka.actor.typed.javadsl.Adapter.toClassic;

@Component
@Log
@Profile("default")
@ConditionalOnProperty(name="spring.kafka.template.default-topic")
public class StreamKafkaConsumer implements KafkaConsumer {

    private static transient ProducerSettings<String, String> kafkaProducerSettings;
    private static transient ActorSystem<Void> system;

    @Value("${spring.kafka.template.default-topic}")
    private transient String topic;

    @Value("${spring.kafka.bootstrap-servers}")
    private transient String bootstrapServers;

    private transient ConsumerSettings<String, String> kafkaConsumerSettings;

    private final transient OffsetStorage db;

    public StreamKafkaConsumer(OffsetStorage db) {
        this.db = db;
    }

    @PostConstruct
    private void initialize(){

        system = ActorSystem.create(Behaviors.empty(), "kafka-producer");

        kafkaConsumerSettings =
                ConsumerSettings.create(toClassic(system), new StringDeserializer(), new StringDeserializer())
                        .withBootstrapServers(bootstrapServers)
                        .withGroupId(topic)
                        .withProperty(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest")
                        .withProperty(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, "true")
                        .withProperty(ConsumerConfig.AUTO_COMMIT_INTERVAL_MS_CONFIG, "5000");
    }


    @Override
    public void consume(){
        consume(param -> {
            log.info("Default Processor");
            return CompletableFuture.completedFuture(Done.getInstance());
        });
    }

    public void consume(Function<ConsumerRecord<String, String>,CompletionStage<Done>> process){
        db.setProcessor(process);
        CompletionStage<Consumer.Control> controlCompletionStage =
                db.loadOffset()
                        .thenApply(
                                fromOffset ->
                                        Consumer.plainSource(
                                                kafkaConsumerSettings,
                                                Subscriptions.assignmentWithOffset(
                                                        new TopicPartition(topic, 0), fromOffset))
                                                .mapAsync(1, process)
                                                .to(Sink.ignore())
                                                .run(system));
        controlCompletionStage.whenComplete((control, throwable) -> {
            log.log(Level.FINE,"Consume Completed");
        });
    }



    @PreDestroy
    private void destroy(){
        CoordinatedShutdown cs = CoordinatedShutdown.get(system);
        cs.run(CoordinatedShutdown.unknownReason());
    }


}
