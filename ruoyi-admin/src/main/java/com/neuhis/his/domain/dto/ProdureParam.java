package com.neuhis.his.domain.dto;

public class ProdureParam {

    private  ProdureParamTypeEnum paramTypeEnum;

    private String paramType;

    private String paramValue;

    public ProdureParamTypeEnum getParamTypeEnum() {
        return paramTypeEnum;
    }

    public void setParamTypeEnum(ProdureParamTypeEnum paramTypeEnum) {
        this.paramTypeEnum = paramTypeEnum;
    }

    public String getParamType() {
        return paramType;
    }

    public void setParamType(String paramType) {
        this.paramType = paramType;
    }

    public String getParamValue() {
        return paramValue;
    }

    public void setParamValue(String paramValue) {
        this.paramValue = paramValue;
    }

    public ProdureParam(ProdureParamTypeEnum paramTypeEnum, String paramType,String paramValue){
        this.paramTypeEnum=paramTypeEnum;
        this.paramType=paramType;
        this.paramValue=paramValue;
    }
}
