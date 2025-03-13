package com.neuhis.his.domain.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class EmployeeVO {

    @NotEmpty(message = "医生工号不能为空")
    @ApiModelProperty(value = "医生工号",required=true)
    private String emplCode;
}
