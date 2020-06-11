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
public class StatusPacket extends DataMapperModel<StatusPacket> implements Packet{

    private String status;
    private int poorSignalLevel;

    @Override
    public HashMap<String, Object> toHashMap() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("status",this.status);
        map.put("poorSignalLevel",this.poorSignalLevel);
        return map;
    }
}
