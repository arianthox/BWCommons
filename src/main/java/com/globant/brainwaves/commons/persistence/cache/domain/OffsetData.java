package com.globant.brainwaves.commons.persistence.cache.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.kafka.common.utils.Crc32;


import javax.persistence.Entity;
import javax.persistence.Id;
import java.io.Serializable;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class OffsetData implements Serializable {

    private static final long serialVersionUID = 2020128099084761252L;

    @Id
    private long offsetKey;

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
            offsetKey = Crc32.crc32(String.format("%s%s", this.consumerId, this.topic).getBytes());
        }
    }


}


