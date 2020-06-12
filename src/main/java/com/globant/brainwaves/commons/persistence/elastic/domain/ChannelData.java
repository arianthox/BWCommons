package com.globant.brainwaves.commons.persistence.elastic.domain;



import com.globant.brainwaves.commons.model.EEGPowerPacket;
import com.globant.brainwaves.commons.model.ESensePacket;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;
import java.util.HashMap;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(indexName = "channel_data")
public class ChannelData implements Serializable {

    private static final long serialVersionUID = 2020128099084761251L;

    @Id
    private String id;

    @NotBlank(message = "Device Id is mandatory")
    private String deviceId;

    private String sessionId;

    private ESensePacket eSense;
    private EEGPowerPacket eegPower;
    private int poorSignalLevel;

}
