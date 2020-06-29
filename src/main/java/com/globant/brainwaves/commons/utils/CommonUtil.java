package com.globant.brainwaves.commons.utils;

import com.globant.brainwaves.commons.model.WavePacket;
import lombok.experimental.UtilityClass;
import lombok.extern.java.Log;

import java.util.Locale;

@Log
@UtilityClass
public class CommonUtil {
    public String getTopicName(WavePacket wavePacket){
        return getTopicName(wavePacket.getPacket().getClass());
    }
    public String getTopicName(Class packetClass){
        return String.join("-", packetClass.getSimpleName().split("(?=\\p{Upper})"));
    }
    public String formatTopicName(String name){
        return String.join("-",name.toLowerCase(Locale.getDefault()).replace("-","_").split("(?=\\p{Upper})"));
    }
}
