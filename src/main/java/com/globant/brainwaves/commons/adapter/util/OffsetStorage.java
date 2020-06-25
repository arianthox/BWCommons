package com.globant.brainwaves.commons.adapter.util;

import akka.Done;
import akka.japi.function.Function;
import com.globant.brainwaves.commons.persistence.elastic.domain.OffsetData;
import com.globant.brainwaves.commons.persistence.elastic.repository.OffsetRepository;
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

    @Setter
    private transient String consumerId;


    private final transient OffsetRepository currentOffset;

    public OffsetStorage(OffsetRepository currentOffset) {
        this.currentOffset = currentOffset;
    }


    public CompletionStage<Done> process(ConsumerRecord<String, String> record) {
        log.log(Level.FINE, "Receiving Message Offset: {0} Value: {2}", new Object[]{record.offset(),  record.value()});

        Optional.of(processor).ifPresent(processor -> {
            try {
                processor.apply(record);
                log.log(Level.FINE, "Persisting Offset {0} for Topic {1}", new Object[]{record.offset(), record.topic()});
                currentOffset.save(OffsetData.builder()
                        .topic(record.topic())
                        .offset(record.offset())
                        .consumerId(consumerId).build());
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        return CompletableFuture.completedFuture(Done.getInstance());
    }

    public CompletionStage<Long> loadOffset(String consumerId,String topic) {
        this.consumerId = consumerId;
        return CompletableFuture.completedFuture(
                Optional.ofNullable(currentOffset.findFirstByConsumerIdAndTopic(consumerId,topic))
                        .orElseGet(() -> OffsetData.builder().offset(0L).build())
                        .getOffset());
    }


}