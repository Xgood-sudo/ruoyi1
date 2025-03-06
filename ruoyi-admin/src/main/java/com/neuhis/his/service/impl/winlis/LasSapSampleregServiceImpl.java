package com.neuhis.his.service.impl.winlis;

import java.util.List;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.Opt;
import cn.hutool.core.util.StrUtil;
import com.neuhis.his.domain.entity.winlis.LasRolPerson;
import com.neuhis.his.domain.entity.winlis.LasRtResult;
import com.neuhis.his.domain.entity.winlis.LasSapSamplereg;
import com.neuhis.his.domain.vo.winlis.LasSapSampleregVo;
import com.neuhis.his.mapper.winlis.LasRolPersonMapper;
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
    @Autowired
    private LasRolPersonMapper latestRolPersonMapper;


    /**
     * 

     * 
     * @param testdate 常规检验登记表
主键
     * @return 常规检验登记表

     */
    @Override
    public LasSapSamplereg selectLasSapSampleregByTestdate(String testdate, String machineid, String sampleId)
    {
        return lasSapSampleregMapper.selectLasSapSampleregByTestdate(testdate, machineid, sampleId);
    }

    @Override
    public LasSapSampleregVo selectLasSapSampleregVo(String testdate, String machineid, String sampleId) {
        //region 查询1：条码信息 Winlis.las_sap_samplereg
        LasSapSampleregVo vo = new LasSapSampleregVo();
        LasSapSamplereg entity =  lasSapSampleregMapper.selectLasSapSampleregByTestdate(testdate, machineid, sampleId);
        if (entity == null) {
            return null;
        }
        BeanUtil.copyProperties(entity, vo);
        //endregion

        //region 查询2：检验结果信息 Winlis.LAS_RT_RESULT
        List<LasRtResult> rtResults = lasRtResultMapper.selectLasRtResultByTestdate(testdate, machineid, sampleId);
        vo.setRtResultList(rtResults);
        //endregion

        //region 查询3: 检验人员信息 Winlis.las_rol_person
        String approverid = entity.getApproverid();
        if (StrUtil.isNotEmpty(approverid)) {
            LasRolPerson lasRolPerson = latestRolPersonMapper.selectLasRolPersonByPersonid(approverid);
            Opt.of(lasRolPerson).ifPresent(en -> vo.setCacardid(en.getCacardid()));
        }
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
