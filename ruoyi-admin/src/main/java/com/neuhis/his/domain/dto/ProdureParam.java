package com.neuhis.his.domain.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ProdureParam {

    private  ProdureParamTypeEnum paramTypeEnum;

    private String paramType;

    private String paramValue;

    public ProdureParam(ProdureParamTypeEnum paramTypeEnum, String paramType,String paramValue){
        this.paramTypeEnum=paramTypeEnum;
        this.paramType=paramType;
        this.paramValue=paramValue;
    }
}
