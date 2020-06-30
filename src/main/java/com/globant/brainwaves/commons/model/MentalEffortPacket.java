package com.globant.brainwaves.commons.model;

import lombok.*;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper=false)
public class MentalEffortPacket extends ParentPacket<MentalEffortPacket,MentalEffortPacket>  implements Packet{

    private double mentalEffort;

}
