package com.neuhis.his.service.winlis;

import com.neuhis.his.domain.entity.winlis.LasRtResult;

import java.util.List;

/**
 * 常规检验结果Service接口
 * 
 * @author ruoyi
 * @date 2025-03-05
 */
public interface ILasRtResultService 
{
    /**
     * 查询常规检验结果
     * 
     * @param testdate 常规检验结果主键
     * @return 常规检验结果
     */
    public LasRtResult selectLasRtResultByTestdate(String testdate);

    /**
     * 查询常规检验结果列表
     * 
     * @param lasRtResult 常规检验结果
     * @return 常规检验结果集合
     */
    public List<LasRtResult> selectLasRtResultList(LasRtResult lasRtResult);

    /**
     * 新增常规检验结果
     * 
     * @param lasRtResult 常规检验结果
     * @return 结果
     */
    public int insertLasRtResult(LasRtResult lasRtResult);

    /**
     * 修改常规检验结果
     * 
     * @param lasRtResult 常规检验结果
     * @return 结果
     */
    public int updateLasRtResult(LasRtResult lasRtResult);

    /**
     * 批量删除常规检验结果
     * 
     * @param testdates 需要删除的常规检验结果主键集合
     * @return 结果
     */
    public int deleteLasRtResultByTestdates(String testdates);

    /**
     * 删除常规检验结果信息
     * 
     * @param testdate 常规检验结果主键
     * @return 结果
     */
    public int deleteLasRtResultByTestdate(String testdate);
}
