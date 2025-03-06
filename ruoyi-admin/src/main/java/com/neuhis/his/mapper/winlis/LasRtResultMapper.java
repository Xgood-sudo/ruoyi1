package com.neuhis.his.mapper.winlis;

import com.neuhis.his.domain.entity.winlis.LasRtResult;

import java.util.List;

/**
 * 常规检验结果Mapper接口
 * 
 * @author ruoyi
 * @date 2025-03-05
 */
public interface LasRtResultMapper 
{
    /**
     * 查询常规检验结果
     * 
     * @param testdate 常规检验结果主键
     * @return 常规检验结果
     */
    List<LasRtResult> selectLasRtResultByTestdate(String testdate, String barcode, String machineid);

    /**
     * 查询常规检验结果列表
     * 
     * @param lasRtResult 常规检验结果
     * @return 常规检验结果集合
     */
    List<LasRtResult> selectLasRtResultList(LasRtResult lasRtResult);
}
