package com.wss.other1;

public class PBestMsg {

    final PsoValue value;
    public PBestMsg(PsoValue v) {
        value = v;
    }

    public PsoValue getValue() {
        return value;
    }

    public String toString() {
        return value.toString();
    }
}
