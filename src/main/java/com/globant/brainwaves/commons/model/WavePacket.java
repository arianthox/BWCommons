package com.globant.brainwaves.commons.model;

import com.globant.brainwaves.commons.adapter.PacketAdapter;
import com.google.gson.annotations.JsonAdapter;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WavePacket<T extends Packet> {

    private String deviceId;
    private String sessionId;

    @JsonAdapter(PacketAdapter.class)
    private T packet;

}
