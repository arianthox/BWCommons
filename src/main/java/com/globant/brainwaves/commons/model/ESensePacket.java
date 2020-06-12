package com.globant.brainwaves.commons.model;


import lombok.*;


@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper=false)
public class ESensePacket extends ParentPacket<ESensePacket> implements Packet {

    private int attention;
    private int meditation;

}
