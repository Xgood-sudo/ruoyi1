package com.neuhis.his.mapper;

import java.util.List;
import com.neuhis.his.domain.entity.BizElecApp;

/**
 * 电子申请单Mapper接口
 * 
 * @author zhangbin
 * @date 2024-05-27
 */
public interface BizElecAppMapper 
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
     * 删除电子申请单
     * 
     * @param id 电子申请单主键
     * @return 结果
     */
    public int deleteBizElecAppById(Long id);

    /**
     * 批量删除电子申请单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizElecAppByIds(String[] ids);
}
