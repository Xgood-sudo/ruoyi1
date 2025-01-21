package com.neuhis.his.common;

public enum ComDictionaryTypeEnum {

    //患者
    MET_MRS_COUNTRY("MET_MRS_COUNTRY","国家"),
    PROVINCE("PROVINCE","省"),
    CITY("CITY","市"),
    DISTRICT("DISTRICT","区"),
    NATION("NATION","民族"),
    PROFESSION("PROFESSION","职业"),
    MARRY_STATE("MARRY_STATE","婚姻状况,已婚03"),
    DCP_MARRY_STATE("DCP_MARRY_STATE","婚姻状况,已婚20"),
    MET_MRS_AREAZIP("MET_MRS_AREAZIP","邮编"),
    RELATIVE("RELATIVE","联系人关系"),

    IDCard("IDCard","证件类型"),


    //职工
    POSITION("POSITION","职务"),

    //医嘱
    USAGE("USAGE","用法"),
    DOSAGEFORM("DOSAGEFORM","剂型"),

    OTHER("",""),

    //手术
    OPSLevl("OPSLevl","手术级别"),
    ANESTYPE("ANESTYPE","麻醉类型"),
    OPSIncision("OPSIncision","切口类型"),
    OPEPOS("OPEPOS","手术部位");

    private String value;
    private String msg;

    private ComDictionaryTypeEnum(String value,String msg){
        this.value=value;
        this.msg=msg;
    }

    public String value() {
        return value;
    }
}
