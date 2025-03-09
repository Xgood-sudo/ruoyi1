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
     * 根据：三要素查询常规检验注册信息
     * @param testdate 常规检验登记表
     * @return 常规检验登记表
     */
    LasSapSamplereg selectLasSapSampleregByTestdate(@Param("testdate")String testdate,@Param("machineid") String machineid,@Param("sampleId") String sampleId);
}
