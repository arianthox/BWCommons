package com.globant.brainwaves.commons.adapter;

import akka.Done;
import com.globant.brainwaves.commons.model.TopicID;

import java.util.function.Consumer;

public interface KafkaProducer {
    void send(Object obj);

    void send(Object obj, Consumer<? super Done> action);

    void send(TopicID topicId, Object obj, Consumer<? super Done> action);

    void send(TopicID topicId,String strMessage, Consumer<? super Done> action);
}
