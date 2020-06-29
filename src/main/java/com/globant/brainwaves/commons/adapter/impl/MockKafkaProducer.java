package com.globant.brainwaves.commons.adapter.impl;


import akka.Done;
import com.globant.brainwaves.commons.adapter.KafkaProducer;
import com.globant.brainwaves.commons.model.TopicID;
import lombok.extern.java.Log;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

@Component
@Log
@Profile("mock")
public class MockKafkaProducer implements KafkaProducer {



    @Override
    public void send(final Object obj){
        send(obj,done -> {
            log.fine("Message sent to Mock Broker");
        });
    }

    @Override
    public void send(final Object obj, Consumer<? super Done> action){
        action.accept(Done.done());
    }

    @Override
    public void send(TopicID topicId, String strMessage, Consumer<? super Done> action) {
        action.accept(Done.done());
    }

    @Override
    public void send(TopicID topicId, Object obj, Consumer<? super Done> action) {
        action.accept(Done.done());
    }

}
