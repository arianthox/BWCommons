package com.globant.brainwaves.commons.adapter;

import akka.Done;

import java.util.function.Consumer;

public interface KafkaProducer {
    void send(Object obj);

    void send(Object obj, Consumer<? super Done> action);

    void send(String topic,Object obj, Consumer<? super Done> action);
}
