package com.neuhis.his.service.impl.winlis;

import java.util.List;

import com.neuhis.his.domain.entity.winlis.LasSapSamplereg;
import com.neuhis.his.mapper.winlis.LasSapSampleregMapper;
import com.neuhis.his.service.winlis.ILasSapSampleregService;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;

/**
 * 样本核收过程：
    1、样本基本信息插入此中
    2、项目核收信息插入LAS_COM_SAMPLEITEM中
    3、将要收费项目信息插入LAS_SAP_ITEMCHARGE(如果没登记,就向该插入)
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

    /**
     * 查询样本核收过程：
    1、样本基本信息插入此中
    2、项目核收信息插入LAS_COM_SAMPLEITEM中
    3、将要收费项目信息插入LAS_SAP_ITEMCHARGE(如果没登记,就向该插入)

     * 
     * @param testdate 样本核收过程：
    1、样本基本信息插入此中
    2、项目核收信息插入LAS_COM_SAMPLEITEM中
    3、将要收费项目信息插入LAS_SAP_ITEMCHARGE(如果没登记,就向该插入)
主键
     * @return 样本核收过程：
    1、样本基本信息插入此中
    2、项目核收信息插入LAS_COM_SAMPLEITEM中
    3、将要收费项目信息插入LAS_SAP_ITEMCHARGE(如果没登记,就向该插入)

     */
    @Override
    public LasSapSamplereg selectLasSapSampleregByTestdate(String testdate)
    {
        return lasSapSampleregMapper.selectLasSapSampleregByTestdate(testdate);
    }

    /**
     * 查询样本核收过程：
    1、样本基本信息插入此中
    2、项目核收信息插入LAS_COM_SAMPLEITEM中
    3、将要收费项目信息插入LAS_SAP_ITEMCHARGE(如果没登记,就向该插入)
列表
     * 
     * @param lasSapSamplereg 样本核收过程：
    1、样本基本信息插入此中
    2、项目核收信息插入LAS_COM_SAMPLEITEM中
    3、将要收费项目信息插入LAS_SAP_ITEMCHARGE(如果没登记,就向该插入)

     * @return 样本核收过程：
    1、样本基本信息插入此中
    2、项目核收信息插入LAS_COM_SAMPLEITEM中
    3、将要收费项目信息插入LAS_SAP_ITEMCHARGE(如果没登记,就向该插入)

     */
    @Override
    public List<LasSapSamplereg> selectLasSapSampleregList(LasSapSamplereg lasSapSamplereg)
    {
        return lasSapSampleregMapper.selectLasSapSampleregList(lasSapSamplereg);
    }

    /**
     * 新增样本核收过程：
    1、样本基本信息插入此中
    2、项目核收信息插入LAS_COM_SAMPLEITEM中
    3、将要收费项目信息插入LAS_SAP_ITEMCHARGE(如果没登记,就向该插入)

     * 
     * @param lasSapSamplereg 样本核收过程：
    1、样本基本信息插入此中
    2、项目核收信息插入LAS_COM_SAMPLEITEM中
    3、将要收费项目信息插入LAS_SAP_ITEMCHARGE(如果没登记,就向该插入)

     * @return 结果
     */
    @Override
    public int insertLasSapSamplereg(LasSapSamplereg lasSapSamplereg)
    {
        return lasSapSampleregMapper.insertLasSapSamplereg(lasSapSamplereg);
    }

    /**
     * 修改样本核收过程：
    1、样本基本信息插入此中
    2、项目核收信息插入LAS_COM_SAMPLEITEM中
    3、将要收费项目信息插入LAS_SAP_ITEMCHARGE(如果没登记,就向该插入)

     * 
     * @param lasSapSamplereg 样本核收过程：
    1、样本基本信息插入此中
    2、项目核收信息插入LAS_COM_SAMPLEITEM中
    3、将要收费项目信息插入LAS_SAP_ITEMCHARGE(如果没登记,就向该插入)

     * @return 结果
     */
    @Override
    public int updateLasSapSamplereg(LasSapSamplereg lasSapSamplereg)
    {
        return lasSapSampleregMapper.updateLasSapSamplereg(lasSapSamplereg);
    }

    /**
     * 批量删除样本核收过程：
    1、样本基本信息插入此中
    2、项目核收信息插入LAS_COM_SAMPLEITEM中
    3、将要收费项目信息插入LAS_SAP_ITEMCHARGE(如果没登记,就向该插入)

     * 
     * @param testdates 需要删除的样本核收过程：
    1、样本基本信息插入此中
    2、项目核收信息插入LAS_COM_SAMPLEITEM中
    3、将要收费项目信息插入LAS_SAP_ITEMCHARGE(如果没登记,就向该插入)
主键
     * @return 结果
     */
    @Override
    public int deleteLasSapSampleregByTestdates(String testdates)
    {
        return lasSapSampleregMapper.deleteLasSapSampleregByTestdates(Convert.toStrArray(testdates));
    }

    /**
     * 删除样本核收过程：
    1、样本基本信息插入此中
    2、项目核收信息插入LAS_COM_SAMPLEITEM中
    3、将要收费项目信息插入LAS_SAP_ITEMCHARGE(如果没登记,就向该插入)
信息
     * 
     * @param testdate 样本核收过程：
    1、样本基本信息插入此中
    2、项目核收信息插入LAS_COM_SAMPLEITEM中
    3、将要收费项目信息插入LAS_SAP_ITEMCHARGE(如果没登记,就向该插入)
主键
     * @return 结果
     */
    @Override
    public int deleteLasSapSampleregByTestdate(String testdate)
    {
        return lasSapSampleregMapper.deleteLasSapSampleregByTestdate(testdate);
    }
}
