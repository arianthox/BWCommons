package com.globant.brainwaves.commons.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.HashMap;

@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
public class MentalEffortPacket extends DataMapperModel<MentalEffortPacket> implements Packet {

    private double mentalEffort;

    @Override
    public String toString() {
        return "MentalEffort: " + getMentalEffort();
    }

    @Override
    public HashMap<String, Object> toHashMap() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("mentalEffort", this.mentalEffort);
        return map;
    }
}
