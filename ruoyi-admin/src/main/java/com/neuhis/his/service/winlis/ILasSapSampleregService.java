package com.neuhis.his.service.winlis;

import com.neuhis.his.domain.entity.winlis.LasSapSamplereg;

import java.util.List;

/**
 * 样本核收过程：
    1、样本基本信息插入此中
    2、项目核收信息插入LAS_COM_SAMPLEITEM中
    3、将要收费项目信息插入LAS_SAP_ITEMCHARGE(如果没登记,就向该插入)
Service接口
 * 
 * @author ruoyi
 * @date 2025-03-05
 */
public interface ILasSapSampleregService 
{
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
    public LasSapSamplereg selectLasSapSampleregByTestdate(String testdate);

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
集合
     */
    public List<LasSapSamplereg> selectLasSapSampleregList(LasSapSamplereg lasSapSamplereg);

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
    public int insertLasSapSamplereg(LasSapSamplereg lasSapSamplereg);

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
    public int updateLasSapSamplereg(LasSapSamplereg lasSapSamplereg);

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
主键集合
     * @return 结果
     */
    public int deleteLasSapSampleregByTestdates(String testdates);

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
    public int deleteLasSapSampleregByTestdate(String testdate);
}
