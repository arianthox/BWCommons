package com.globant.brainwaves.commons.model;

import com.globant.brainwaves.commons.persistence.elastic.domain.BufferRawData;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.HashMap;


@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
public class BlinkPacket extends DataMapperModel<BlinkPacket> implements Packet {

    private int blinkStrength;

    @Override
    public String toString() {
        return "Blink: " + getBlinkStrength();
    }

    @Override
    public HashMap<String, Object> toHashMap() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("blinkStrength", this.blinkStrength);
        return map;
    }


}
