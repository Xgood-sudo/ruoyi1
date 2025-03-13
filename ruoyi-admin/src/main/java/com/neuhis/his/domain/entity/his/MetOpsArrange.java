package com.neuhis.his.domain.entity.his;

import java.util.Date;

/**
 * 手术人员安排
 */
public class MetOpsArrange {
    /**
     * 手术序号
     */
    private String operationno;

    /**
     * 角色编码
     */
    private String roleCode;

    /**
     * 员工代码
     */
    private String emplCode;

    /**
     * 员工姓名
     */
    private String emplName;

    /**
     * 0术前安排/1术后记录
     */
    private String foreFlag;

    /**
     * 操作员
     */
    private String operCode;

    /**
     * 操作时间
     */
    private Date operDate;

    /**
     * 状态：正常/加班/直落等
     */
    private String operKind;

    public String getOperationno() {
        return operationno;
    }

    public void setOperationno(String operationno) {
        this.operationno = operationno;
    }

    public String getRoleCode() {
        return roleCode;
    }

    public void setRoleCode(String roleCode) {
        this.roleCode = roleCode;
    }

    public String getEmplCode() {
        return emplCode;
    }

    public void setEmplCode(String emplCode) {
        this.emplCode = emplCode;
    }

    public String getEmplName() {
        return emplName;
    }

    public void setEmplName(String emplName) {
        this.emplName = emplName;
    }

    public String getForeFlag() {
        return foreFlag;
    }

    public void setForeFlag(String foreFlag) {
        this.foreFlag = foreFlag;
    }

    public String getOperCode() {
        return operCode;
    }

    public void setOperCode(String operCode) {
        this.operCode = operCode;
    }

    public Date getOperDate() {
        return operDate;
    }

    public void setOperDate(Date operDate) {
        this.operDate = operDate;
    }

    public String getOperKind() {
        return operKind;
    }

    public void setOperKind(String operKind) {
        this.operKind = operKind;
    }
}