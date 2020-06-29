package com.globant.brainwaves.commons.model;

import java.util.Collections;
import java.util.logging.Level;

public class ParentPacket<T> extends DataMapperModel<T> implements Packet{


    @Override
    public String toString() {
        return Collections.singletonList(toHashMap()).toString();
    }

    @Override
    public Level getLogLevel(){
        return Level.INFO;
    }

}
