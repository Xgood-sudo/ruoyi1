package com.neuhis.his.service;

import java.util.List;

import com.ruoyi.common.core.domain.AjaxResult;
import com.neuhis.his.domain.entity.BizElecApp;

/**
 * 电子申请单Service接口
 * 
 * @author zhangbin
 * @date 2024-05-27
 */
public interface IBizElecAppService 
{
    /**
     * 查询电子申请单
     * 
     * @param id 电子申请单主键
     * @return 电子申请单
     */
    public BizElecApp selectBizElecAppById(Long id);

    /**
     * 查询电子申请单列表
     * 
     * @param bizElecApp 电子申请单
     * @return 电子申请单集合
     */
    public List<BizElecApp> selectBizElecAppList(BizElecApp bizElecApp);

    /**
     * 新增电子申请单
     * 
     * @param bizElecApp 电子申请单
     * @return 结果
     */
    public int insertBizElecApp(BizElecApp bizElecApp);

    /**
     * 修改电子申请单
     * 
     * @param bizElecApp 电子申请单
     * @return 结果
     */
    public int updateBizElecApp(BizElecApp bizElecApp);

    /**
     * 批量删除电子申请单
     * 
     * @param ids 需要删除的电子申请单主键集合
     * @return 结果
     */
    public int deleteBizElecAppByIds(String ids);

    /**
     * 删除电子申请单信息
     * 
     * @param id 电子申请单主键
     * @return 结果
     */
    public int deleteBizElecAppById(Long id);

    public void check(BizElecApp bizElecApp);

    public AjaxResult changeOnLineStatus(BizElecApp bizElecApp);

    public AjaxResult importShuyuWuJia(BizElecApp bizElecApp);
}
