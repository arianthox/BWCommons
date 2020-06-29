package com.globant.brainwaves.commons.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WavePacket<T extends Packet> {

    private String deviceId;
    private String sessionId;
    private Instant instant;
    private T packet;



}
