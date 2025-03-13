package com.neuhis.his.domain.entity.his;

import java.math.BigDecimal;

public class FinOpbAccountlist {
    private String idenno;

    private String name;

    private BigDecimal shul;

    private String maincardno;

    private String flag;

    private String mergeOper;

    public String getIdenno() {
        return idenno;
    }

    public void setIdenno(String idenno) {
        this.idenno = idenno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getShul() {
        return shul;
    }

    public void setShul(BigDecimal shul) {
        this.shul = shul;
    }

    public String getMaincardno() {
        return maincardno;
    }

    public void setMaincardno(String maincardno) {
        this.maincardno = maincardno;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getMergeOper() {
        return mergeOper;
    }

    public void setMergeOper(String mergeOper) {
        this.mergeOper = mergeOper;
    }
}