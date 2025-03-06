package com.neuhis.his.mapper.winlis;

import com.neuhis.his.domain.entity.winlis.LasSapSamplereg;

import java.util.List;

/**
 * 常规检验登记表
Mapper接口
 * 
 * @author ruoyi
 * @date 2025-03-05
 */
public interface LasSapSampleregMapper 
{
    /**
     * 

     * 
     * @param testdate 常规检验登记表
     * @return 常规检验登记表
     */
    public LasSapSamplereg selectLasSapSampleregByTestdate(String testdate, String barcode, String machineid);

    /**
     * 
列表
     * 
     * @param lasSapSamplereg 常规检验登记表

     * @return 常规检验登记表
集合
     */
    public List<LasSapSamplereg> selectLasSapSampleregList(LasSapSamplereg lasSapSamplereg);
}
