package com.neuhis.his.mapper.winlis;

import com.neuhis.his.domain.entity.winlis.LasSapSamplereg;
import org.apache.ibatis.annotations.Param;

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
    LasSapSamplereg selectLasSapSampleregByTestdate(@Param("testdate")String testdate,@Param("machineid") String machineid,@Param("sampleId") String sampleId);

    /**
     * 
列表
     * 
     * @param lasSapSamplereg 常规检验登记表

     * @return 常规检验登记表
集合
     */
    List<LasSapSamplereg> selectLasSapSampleregList(LasSapSamplereg lasSapSamplereg);
}
