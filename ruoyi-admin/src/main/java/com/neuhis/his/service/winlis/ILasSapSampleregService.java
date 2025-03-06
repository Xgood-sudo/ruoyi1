package com.neuhis.his.service.winlis;

import com.neuhis.his.domain.entity.winlis.LasSapSamplereg;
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
     * 

     * 
     * @param testdate 常规检验登记表
主键
     * @return 常规检验登记表

     */
    LasSapSamplereg selectLasSapSampleregByTestdate(String testdate, String machineid, String sampleId);

    /**
     * 返回一个试管检验条码信息和检验结果明细信息
     * @param testdate 检验时间
     * @param barcode 条码
     * @param machineid 机器
     */
    LasSapSampleregVo selectLasSapSampleregVo(String testdate, String machineid, String sampleId);

    /**
     *
     * @param lasSapSamplereg 常规检验登记表
     * @return 常规检验登记表
     */
    List<LasSapSamplereg> selectLasSapSampleregList(LasSapSamplereg lasSapSamplereg);
}
