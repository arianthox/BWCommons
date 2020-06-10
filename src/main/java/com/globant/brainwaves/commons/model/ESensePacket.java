package com.globant.brainwaves.commons.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashMap;


@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ESensePacket implements Packet {

    private int attention;
    private int meditation;


    @Override
    public String toString() {
        return "Att" + getAttention();
    }

    @Override
    public HashMap<String, Object> toHashMap() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("attention", this.attention);
        map.put("meditation", this.meditation);
        return map;
    }
}
