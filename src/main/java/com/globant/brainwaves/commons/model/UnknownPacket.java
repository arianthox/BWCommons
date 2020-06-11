package com.globant.brainwaves.commons.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collections;
import java.util.HashMap;

@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
public class UnknownPacket extends DataMapperModel<UnknownPacket> implements Packet{

    @Override
    public HashMap<String, Object> toHashMap() {
        return (HashMap<String, Object>) Collections.EMPTY_MAP;
    }
}
