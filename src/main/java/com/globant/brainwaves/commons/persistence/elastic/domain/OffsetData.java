package com.globant.brainwaves.commons.persistence.elastic.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.kafka.common.utils.Crc32;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

import java.io.Serializable;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(indexName = "offset_data")
public class OffsetData implements Serializable {

    private static final long serialVersionUID = 2020128099084761252L;

    @Id
    private String key;

    private String consumerId;

    private String topic;

    private Long offset;

    public static OffsetDataBuilder builder() {
        return new OffsetDataBuilder(){
            @Override
            public OffsetData build() {
                prebuild();
                return super.build();
            }
        };
    }

    public static class OffsetDataBuilder  {
        void prebuild(){
            key= String.valueOf(Crc32.crc32(String.format("%s%s", this.consumerId, this.topic).getBytes()));
        }
    }


}


