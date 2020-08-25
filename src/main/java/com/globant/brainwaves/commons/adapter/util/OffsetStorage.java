package com.globant.brainwaves.commons.adapter.util;

import akka.Done;
import akka.japi.function.Function;
import com.globant.brainwaves.commons.model.TopicID;
import com.globant.brainwaves.commons.persistence.cache.domain.OffsetData;
import com.globant.brainwaves.commons.persistence.cache.repository.OffsetRepository;
import io.vavr.Tuple;
import io.vavr.collection.Stream;
import lombok.Setter;
import lombok.extern.java.Log;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.TopicPartition;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.logging.Level;
import java.util.stream.Collectors;

@Log
@Component
@Scope("prototype")
public class OffsetStorage {

    @Setter
    private transient Map<String, Optional<Function<ConsumerRecord<String, String>, CompletionStage<Done>>>> processors;

    @Setter
    private transient String consumerId;
    private final transient OffsetRepository currentOffset;

    private static Function<ConsumerRecord<String, String>, CompletionStage<Done>> defaultFunction = param -> {
        log.log(Level.WARNING, "Undefined Processor for {0}", param.topic());
        return CompletableFuture.completedFuture(Done.getInstance());
    };


    public OffsetStorage(OffsetRepository currentOffset) {
        this.currentOffset = currentOffset;
    }


    public CompletionStage<Done> process(ConsumerRecord<String, String> record) {
        log.log(Level.FINE, "Receiving Message Offset: {0} Value: {2}", new Object[]{record.offset(), record.value()});

        Optional.of(processors.getOrDefault(record.topic(), Optional.of(defaultFunction))).ifPresent(processor -> {

            processor.ifPresent(p -> {
                try {
                    p.apply(record);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });

            log.log(Level.FINEST, "Persisting Offset {0} for Topic {1}", new Object[]{record.offset(), record.topic()});

            currentOffset.save(OffsetData.builder()
                    .topic(record.topic())
                    .value(record.offset())
                    .consumerId(consumerId)
                    .build());

        });

        return CompletableFuture.completedFuture(Done.getInstance());
    }

    public CompletionStage<Map<TopicPartition, Long>> loadOffset(String consumerId, TopicID... topics) {
        this.consumerId = consumerId;
        processors = Stream.of(topics).map(topicID -> Tuple.of(topicID.toString(), topicID.getConsumerProcess())).collect(Collectors.toMap(p -> p._1, p -> p._2));
        return CompletableFuture.completedFuture(Stream.of(topics).map(topicID -> {
            Long offset = currentOffset.findById(OffsetData.builder().consumerId(consumerId).topic(topicID.toString()).build().getId()).orElseGet(() -> OffsetData.builder().value(0L).build()).getValue();
            return Tuple.of(new TopicPartition(topicID.toString(), 0), offset);
        }).collect(Collectors.toMap(p -> p._1, p -> p._2)));
    }

}