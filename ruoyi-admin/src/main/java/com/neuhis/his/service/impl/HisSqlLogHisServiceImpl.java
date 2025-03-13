package com.neuhis.his.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.utils.RedisUtils;
import com.neuhis.his.common.GlobalConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neuhis.his.mapper.his.HisSqlLogHisMapper;
import com.neuhis.his.domain.entity.HisSqlLogHis;
import com.neuhis.his.service.IHisSqlLogHisService;
import com.ruoyi.common.core.text.Convert;

/**
 * His系统Sql历史记录Service业务层处理
 * 
 * @author zhangbin
 * @date 2024-05-08
 */
@Service
@Slf4j
public class HisSqlLogHisServiceImpl implements IHisSqlLogHisService 
{
    @Autowired
    private HisSqlLogHisMapper hisSqlLogHisMapper;

    /**
     * 查询His系统Sql历史记录
     * 
     * @param sqlId His系统Sql历史记录主键
     * @return His系统Sql历史记录
     */
    @Override
    public HisSqlLogHis selectHisSqlLogHisBySqlId(String sqlId)
    {
        return hisSqlLogHisMapper.selectHisSqlLogHisBySqlId(sqlId);
    }

    @Override
    public HisSqlLogHis selectHisSqlLogHisBySqlIdCache(String sqlId)
    {
        if(StringUtils.isBlank(sqlId)) return null;
        HisSqlLogHis model = RedisUtils.get(GlobalConstants.REDIS_SQL_LOG + sqlId, HisSqlLogHis.class);
        try {
            if (model == null) {
                model = hisSqlLogHisMapper.selectHisSqlLogHisBySqlId(sqlId);
                if (model != null) {
                    RedisUtils.set(GlobalConstants.REDIS_SQL_LOG + sqlId, model, 60L * 60 * 24);
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return model;
    }

    /**
     * 查询His系统Sql历史记录列表
     * 
     * @param hisSqlLogHis His系统Sql历史记录
     * @return His系统Sql历史记录
     */
    @Override
    public List<HisSqlLogHis> selectHisSqlLogHisList(HisSqlLogHis hisSqlLogHis)
    {
        return hisSqlLogHisMapper.selectHisSqlLogHisList(hisSqlLogHis);
    }

    /**
     * 新增His系统Sql历史记录
     * 
     * @param hisSqlLogHis His系统Sql历史记录
     * @return 结果
     */
    @Override
    public int insertHisSqlLogHis(HisSqlLogHis hisSqlLogHis)
    {
        hisSqlLogHis.setCreateTime(DateUtils.getNowDate());
        return hisSqlLogHisMapper.insertHisSqlLogHis(hisSqlLogHis);
    }

    /**
     * 修改His系统Sql历史记录
     * 
     * @param hisSqlLogHis His系统Sql历史记录
     * @return 结果
     */
    @Override
    public int updateHisSqlLogHis(HisSqlLogHis hisSqlLogHis)
    {
        return hisSqlLogHisMapper.updateHisSqlLogHis(hisSqlLogHis);
    }

    /**
     * 批量删除His系统Sql历史记录
     * 
     * @param sqlIds 需要删除的His系统Sql历史记录主键
     * @return 结果
     */
    @Override
    public int deleteHisSqlLogHisBySqlIds(String sqlIds)
    {
        return hisSqlLogHisMapper.deleteHisSqlLogHisBySqlIds(Convert.toStrArray(sqlIds));
    }

    /**
     * 删除His系统Sql历史记录信息
     * 
     * @param sqlId His系统Sql历史记录主键
     * @return 结果
     */
    @Override
    public int deleteHisSqlLogHisBySqlId(String sqlId)
    {
        return hisSqlLogHisMapper.deleteHisSqlLogHisBySqlId(sqlId);
    }
}
