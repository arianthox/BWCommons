package com.globant.brainwaves.commons.model;


import com.globant.brainwaves.commons.persistence.elastic.domain.BufferRawData;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.logging.Level;

@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper=false)
public class BufferRawPacket extends ParentPacket<BufferRawData>  implements Packet {

    public int[] bufferRawEeg;

    @Override
    public Level getLogLevel(){
        return Level.FINE;
    }



}
