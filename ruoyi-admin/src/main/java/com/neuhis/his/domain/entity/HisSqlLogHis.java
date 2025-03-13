package com.neuhis.his.domain.entity;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * His系统Sql历史记录对象 his_sql_log_his
 * 
 * @author zhangbin
 * @date 2024-05-08
 */
public class HisSqlLogHis extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private String sqlId;

    /** SQL文本 */
    @Excel(name = "SQL文本")
    private String sqlText;

    /**  */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "", width = 30, dateFormat = "yyyy-MM-dd")
    private Date lastActiveTime;

    /**  */
    @Excel(name = "")
    private String parsingSchemaName;

    /**  */
    @Excel(name = "")
    private String MODULE;

    /**  */
    @Excel(name = "")
    private String MACHINE;

    /**  */
    @Excel(name = "")
    private String TERMINAL;

    /**  */
    @Excel(name = "")
    private String PROGRAM;

    public void setSqlId(String sqlId)
    {
        this.sqlId = sqlId;
    }

    public String getSqlId()
    {
        return sqlId;
    }
    public void setSqlText(String sqlText) 
    {
        this.sqlText = sqlText;
    }

    public String getSqlText() 
    {
        return sqlText;
    }
    public void setLastActiveTime(Date lastActiveTime) 
    {
        this.lastActiveTime = lastActiveTime;
    }

    public Date getLastActiveTime() 
    {
        return lastActiveTime;
    }
    public void setParsingSchemaName(String parsingSchemaName) 
    {
        this.parsingSchemaName = parsingSchemaName;
    }

    public String getParsingSchemaName() 
    {
        return parsingSchemaName;
    }
    public void setMODULE(String MODULE) 
    {
        this.MODULE = MODULE;
    }

    public String getMODULE() 
    {
        return MODULE;
    }
    public void setMACHINE(String MACHINE) 
    {
        this.MACHINE = MACHINE;
    }

    public String getMACHINE() 
    {
        return MACHINE;
    }
    public void setTERMINAL(String TERMINAL) 
    {
        this.TERMINAL = TERMINAL;
    }

    public String getTERMINAL() 
    {
        return TERMINAL;
    }
    public void setPROGRAM(String PROGRAM) 
    {
        this.PROGRAM = PROGRAM;
    }

    public String getPROGRAM() 
    {
        return PROGRAM;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("sqlId", getSqlId())
            .append("sqlText", getSqlText())
            .append("lastActiveTime", getLastActiveTime())
            .append("parsingSchemaName", getParsingSchemaName())
            .append("MODULE", getMODULE())
            .append("MACHINE", getMACHINE())
            .append("TERMINAL", getTERMINAL())
            .append("PROGRAM", getPROGRAM())
            .append("createTime", getCreateTime())
            .toString();
    }
}
