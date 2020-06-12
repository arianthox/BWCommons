package com.globant.brainwaves.commons.adapter.util;

import akka.Done;
import akka.japi.function.Function;
import lombok.Setter;
import lombok.extern.java.Log;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.logging.Level;

@Log
@Component
public class OffsetStorage {

    @Setter
    private transient Function<ConsumerRecord<String, String>, CompletionStage<Done>> processor;

    public CompletionStage<Done> process(ConsumerRecord<String, String> record) {
        log.log(Level.INFO,"Receiving Message Offset: {0} Key: {1} Value: {2}", new Object[]{record.offset(),record.key(), record.value()});
        Optional.of(processor).ifPresent(processor -> {
            try {
                processor.apply(record);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        return CompletableFuture.completedFuture(Done.getInstance());
    }

    public CompletionStage<Long> loadOffset() {
        return CompletableFuture.completedFuture(Long.valueOf(0));
    }


}