package com.neuhis.his.service.winlis;

import com.neuhis.his.domain.entity.winlis.LasSapCadata;
import com.neuhis.his.domain.entity.winlis.LasSapSamplereg;
import com.neuhis.his.domain.vo.bjca.CaResultVo;
import com.neuhis.his.domain.vo.winlis.LasSapCadataWatingSignVo;
import com.neuhis.his.domain.vo.winlis.LasSapSampleregVo;

import java.util.List;

/**
 * 常规检验登记表
Service接口
 * 
 * @author ruoyi
 * @date 2025-03-05
 */
public interface ILasSapSampleregService 
{
    /**
     * 返回一个试管检验条码信息和检验结果明细信息
     * @param testdate 检验时间
     * @param machineid 机器
     * @param sampleId 样本号
     */
    LasSapSampleregVo selectLasSapSampleregVo(String testdate, String machineid, String sampleId);
    /**
     * 查询等待CA签名的列表
     * @param testdateLike，查询时间：2025，202503
     */
    List<LasSapCadataWatingSignVo> selectWaitingCaSignList(String testdateLike, Integer limit);

    /**
     * 插入CA数据
     */
    int insertLasSapCaData(LasSapCadataWatingSignVo watingSignVo, CaResultVo caResultVo);
}
