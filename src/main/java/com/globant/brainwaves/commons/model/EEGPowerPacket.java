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
public class EEGPowerPacket implements Packet {

    private long delta, theta, lowAlpha, highAlpha, lowBeta, highBeta, lowGamma, highGamma;


    @Override
    public String toString() {
        return "Gamma" + getHighGamma();
    }

    @Override
    public HashMap<String, Object> toHashMap() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("delta", this.delta);
        map.put("theta", this.theta);
        map.put("lowAlpha", this.lowAlpha);
        map.put("highAlpha", this.highAlpha);
        map.put("lowBeta", this.lowBeta);
        map.put("highBeta", this.highBeta);
        map.put("lowGamma", this.lowGamma);
        map.put("highGamma", this.highGamma);

        return map;
    }
}
