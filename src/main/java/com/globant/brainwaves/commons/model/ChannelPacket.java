package com.globant.brainwaves.commons.model;


import com.globant.brainwaves.commons.persistence.elastic.domain.BufferRawData;
import lombok.*;

import java.util.HashMap;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper=false)
public class ChannelPacket extends DataMapperModel<ChannelPacket> implements Packet {

    private ESensePacket eSense;
    private EEGPowerPacket eegPower;
    private int poorSignalLevel;


    @Override
    public String toString() {
        return eSense.toString() + eegPower.toString() + poorSignalLevel;
    }

    @Override
    public HashMap<String, Object> toHashMap() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("eSense", this.eSense);
        map.put("eegPower", this.eegPower);
        map.put("poorSignalLevel", this.poorSignalLevel);
        return map;
    }
}
