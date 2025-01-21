package com.neuhis.his.domain.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ComUndrugZtFeeGroupItem {

    private String packageCode;

    private String feeCode;

    private BigDecimal feeCodePrice;

}
