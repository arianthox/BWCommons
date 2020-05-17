package com.globant.brainwaves.commons.adapter;

import akka.Done;
import akka.japi.function.Function;
import org.apache.kafka.clients.consumer.ConsumerRecord;

import java.util.concurrent.CompletionStage;

public interface KafkaConsumer {
    void consume();
    void consume(Function<ConsumerRecord<String, String>, CompletionStage<Done>> process);
}
