package com.globant.brainwaves.commons.model;

import akka.Done;
import akka.japi.function.Function;
import com.globant.brainwaves.commons.utils.CommonUtil;
import org.apache.kafka.clients.consumer.ConsumerRecord;

import java.util.Optional;
import java.util.concurrent.CompletionStage;
import java.util.function.Consumer;

public enum TopicID {
    DEFAULT("default"),
    CHANNEL("%s_channel"),
    MATCHER_TRAINER(),
    MATCHER(),
    MATCHER_RESULT(),
    THINK_GEAR_READER();

    private String topic;
    private Function<ConsumerRecord<String, String>, CompletionStage<Done>> consumerProcess;
    private Consumer<? super Done> producerAction;

    TopicID(String prefix) {
        this.topic = prefix;
    }

    TopicID() {
        this.topic = CommonUtil.formatTopicName(this.name().toLowerCase());
    }

    public TopicID from(Class<? extends Packet> packetClass) {
        this.topic = CommonUtil.formatTopicName(String.format(topic, CommonUtil.getTopicName(packetClass)));
        return this;
    }

    public TopicID setConsumerProcess(Function<ConsumerRecord<String, String>, CompletionStage<Done>> consumerProcess) {
        this.consumerProcess = consumerProcess;
        return this;
    }

    public Optional<Function<ConsumerRecord<String, String>, CompletionStage<Done>>> getConsumerProcess(){
        return Optional.ofNullable(consumerProcess);
    }

    public Optional<Consumer<? super Done>> getProducerAction() {
        return Optional.ofNullable(producerAction);
    }

    public TopicID setProducerAction(Consumer<? super Done> producerAction) {
        this.producerAction = producerAction;
        return this;
    }

    @Override
    public String toString() {
        return this.topic;
    }
}
