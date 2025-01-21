package com.neuhis.his.service;

import java.util.List;
import com.neuhis.his.domain.entity.HisSqlLogHis;

/**
 * His系统Sql历史记录Service接口
 * 
 * @author zhangbin
 * @date 2024-05-08
 */
public interface IHisSqlLogHisService 
{
    /**
     * 查询His系统Sql历史记录
     * 
     * @param sqlId His系统Sql历史记录主键
     * @return His系统Sql历史记录
     */
    public HisSqlLogHis selectHisSqlLogHisBySqlId(String sqlId);

    public HisSqlLogHis selectHisSqlLogHisBySqlIdCache(String sqlId);

    /**
     * 查询His系统Sql历史记录列表
     * 
     * @param hisSqlLogHis His系统Sql历史记录
     * @return His系统Sql历史记录集合
     */
    public List<HisSqlLogHis> selectHisSqlLogHisList(HisSqlLogHis hisSqlLogHis);

    /**
     * 新增His系统Sql历史记录
     * 
     * @param hisSqlLogHis His系统Sql历史记录
     * @return 结果
     */
    public int insertHisSqlLogHis(HisSqlLogHis hisSqlLogHis);

    /**
     * 修改His系统Sql历史记录
     * 
     * @param hisSqlLogHis His系统Sql历史记录
     * @return 结果
     */
    public int updateHisSqlLogHis(HisSqlLogHis hisSqlLogHis);

    /**
     * 批量删除His系统Sql历史记录
     * 
     * @param sqlIds 需要删除的His系统Sql历史记录主键集合
     * @return 结果
     */
    public int deleteHisSqlLogHisBySqlIds(String sqlIds);

    /**
     * 删除His系统Sql历史记录信息
     * 
     * @param sqlId His系统Sql历史记录主键
     * @return 结果
     */
    public int deleteHisSqlLogHisBySqlId(String sqlId);
}
