package com.ruoyi.common.enums;

/**
 * 数据源
 * 
 * @author ruoyi
 */
public enum DataSourceType
{
    /**
     * 主库，MySQL,若依框架库
     */
    MASTER,

    /**
     * 从库，一般HIS业务库
     */
    SLAVE,

    Db1,//如：WinLis
    Db2,//如：Pacs
    Db3,//如，手麻
    ;
}
