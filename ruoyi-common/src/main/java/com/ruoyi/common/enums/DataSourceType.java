package com.ruoyi.common.enums;

import com.ruoyi.common.annotation.DataSource;

/**
 * 数据源
 * 
 * @author ruoyi
 * {@link DataSource}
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

    /**
     * DruidConfig#winlisDataSource
     */
    WINLIS,
    /**
     * DruidConfig#pacsDataSource
     */
    PACS,
    /**
     * DruidConfig#orisDataSource
     */
    ORIS,
    DB1,
    DB2,
    DB3,
    ;
}
