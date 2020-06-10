package com.globant.brainwaves.commons.model;

import java.util.HashMap;

/**
 * Created by root on 19.05.2017.
 */
public class UnknownPacket implements Packet{

    @Override
    public HashMap<String, Object> toHashMap() {
        HashMap<String, Object> map = new HashMap<>();
        return map;
    }
}
