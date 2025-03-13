package com.neuhis.his.domain.entity;

import java.util.Date;

/**
 * Robin 2024-7-24
 */
public class LicenseEntity {
    private String cpuId;
    private Date expireDate;
    private String hospitalId;
    private String hospitalName;
    private String platformCode;

    private String platformUrl;
    public String getCpuId() {
        return cpuId;
    }

    public void setCpuId(String cpuId) {
        this.cpuId = cpuId;
    }

    public Date getExpireDate() {
        return expireDate;
    }

    public void setExpiredDate(Date expiredDate) {
        this.expireDate = expiredDate;
    }

    public String getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(String hospitalId) {
        this.hospitalId = hospitalId;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getPlatformCode() {
        return platformCode;
    }

    public void setPlatformCode(String platformCode) {
        this.platformCode = platformCode;
    }

    public String getPlatformUrl() {
        return platformUrl;
    }

    public void setPlatformUrl(String platformUrl) {
        this.platformUrl = platformUrl;
    }
}
