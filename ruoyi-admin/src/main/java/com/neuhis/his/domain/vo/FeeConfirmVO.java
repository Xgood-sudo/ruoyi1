package com.neuhis.his.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.v3.oas.annotations.Hidden;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
@ApiModel(value = "FeeConfirmVO-住院确费入参类", description = "住院确费入参类")
public class FeeConfirmVO {

    @NotNull(message = "系统类型不能为空")
    @ApiModelProperty(value = "系统类型，1：lis,2：pacs", example = "1")
    private Integer sourcetype;

    //费用操作类型 --1收费,2退费
    @NotNull(message = "费用操作类型不能为空")
    @ApiModelProperty(value = "费用操作类型，1：收费", example = "1")
    private Integer feetype;

    @NotBlank(message = "住院流水号不能为空")
    @ApiModelProperty(value = "住院流水号", example = "ZY010001970076")
    private String inpatientno;

    @NotBlank(message = "医嘱流水号/申请单号不能为空")
    @ApiModelProperty(value = "HIS医嘱流水号或pacs申请单号", example = "566434128")
    private String prmMoorder;

    @NotBlank(message = "操作员Id不能为空")
    @ApiModelProperty(value = "操作员Id", example = "000626")
    private String operId;

    @ApiModelProperty(value = "收费日期", dataType = "java.sql.DateTime", hidden = true,example = "2024-01-01 12:18:48")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone="GMT+8")
    private Date feeDate;

    @ApiModelProperty(value = "操作日期", dataType = "java.sql.DateTime", hidden = true,example = "2024-01-01 12:18:48")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone="GMT+8")
    private Date operDate;
}
