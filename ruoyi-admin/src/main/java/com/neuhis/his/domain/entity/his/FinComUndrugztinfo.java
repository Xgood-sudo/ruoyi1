package com.neuhis.his.domain.entity.his;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class FinComUndrugztinfo {
    private String packageCode;

    private String itemCode;

    private BigDecimal sortId;

    private String operCode;

    private Date operDate;

    private String spellCode;

    private String wbCode;

    private String inputCode;

    private String validState;

    private BigDecimal qty;

    private String packageName;

    private String itemName;

    private String inputCodeNew;

    private FinComUndruginfo finComUndruginfo;
}