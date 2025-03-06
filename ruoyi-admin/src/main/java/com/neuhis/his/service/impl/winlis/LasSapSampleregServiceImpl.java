package com.neuhis.his.service.impl.winlis;

import java.util.List;

import cn.hutool.core.bean.BeanUtil;
import com.neuhis.his.domain.entity.winlis.LasRtResult;
import com.neuhis.his.domain.entity.winlis.LasSapSamplereg;
import com.neuhis.his.domain.vo.winlis.LasSapSampleregVo;
import com.neuhis.his.mapper.winlis.LasRtResultMapper;
import com.neuhis.his.mapper.winlis.LasSapSampleregMapper;
import com.neuhis.his.service.winlis.ILasSapSampleregService;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 常规检验登记表
Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-03-05
 */
@DataSource(value = DataSourceType.WINLIS)
@Service
public class LasSapSampleregServiceImpl implements ILasSapSampleregService
{
    @Autowired
    private LasSapSampleregMapper lasSapSampleregMapper;
    @Autowired
    private LasRtResultMapper lasRtResultMapper;


    /**
     * 

     * 
     * @param testdate 常规检验登记表
主键
     * @return 常规检验登记表

     */
    @Override
    public LasSapSamplereg selectLasSapSampleregByTestdate(String testdate, String barcode, String machineid)
    {
        return lasSapSampleregMapper.selectLasSapSampleregByTestdate(testdate, barcode, machineid);
    }

    @Override
    public LasSapSampleregVo selectLasSapSampleregVo(String testdate, String barcode, String machineid) {
        //region 查询1：条码信息
        LasSapSampleregVo vo = new LasSapSampleregVo();
        LasSapSamplereg entity =  lasSapSampleregMapper.selectLasSapSampleregByTestdate(testdate, barcode, machineid);
        BeanUtil.copyProperties(entity, vo);
        //endregion

        //region 查询2：检验结果信息
        List<LasRtResult> rtResults = lasRtResultMapper.selectLasRtResultByTestdate(testdate, barcode, machineid);
        vo.setRtResultList(rtResults);
        //endregion
        return vo;
    }

    /**
     * 
列表
     * 
     * @param lasSapSamplereg 常规检验登记表

     * @return 常规检验登记表

     */
    @Override
    public List<LasSapSamplereg> selectLasSapSampleregList(LasSapSamplereg lasSapSamplereg)
    {
        return lasSapSampleregMapper.selectLasSapSampleregList(lasSapSamplereg);
    }
}
