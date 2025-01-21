package com.neuhis.his.common;

public enum SexEnum {
    U("U","未知"),
    M("M","男"),
    F("F","女"),
    O("O","其他"),
    A("A","全部");

    private String value;
    private String msg;

    private SexEnum(String value, String msg){
        this.value=value;
        this.msg=msg;
    }

    public String value() {
        return value;
    }

    public String msg() {
        return msg;
    }
}
