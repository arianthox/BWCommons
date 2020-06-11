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
public class FamiliarityPacket extends DataMapperModel<FamiliarityPacket> implements Packet {

    private double familiarity;

    @Override
    public String toString() {
        return "Familiarity: " + getFamiliarity();
    }

    @Override
    public HashMap<String, Object> toHashMap() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("familiarity", this.familiarity);
        return map;
    }
}
