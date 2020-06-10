package com.globant.brainwaves.commons.model;


import com.globant.brainwaves.commons.persistence.elastic.domain.BufferRawData;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper=false)
public class BufferRawPacket extends DataMapperModel<BufferRawData> implements Packet {

    public int[] bufferRawEeg;

}
