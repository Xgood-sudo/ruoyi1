package com.neuhis.his.mapper;

import java.util.List;
import com.neuhis.his.domain.entity.BizJobSwitch;

/**
 * 任务开关管理Mapper接口
 * 
 * @author zhangbin
 * @date 2024-05-10
 */
public interface BizJobSwitchMapper 
{
    /**
     * 查询任务开关管理
     * 
     * @param id 任务开关管理主键
     * @return 任务开关管理
     */
    public BizJobSwitch selectBizJobSwitchById(Long id);

    /**
     * 查询任务开关管理列表
     * 
     * @param bizJobSwitch 任务开关管理
     * @return 任务开关管理集合
     */
    public List<BizJobSwitch> selectBizJobSwitchList(BizJobSwitch bizJobSwitch);

    /**
     * 新增任务开关管理
     * 
     * @param bizJobSwitch 任务开关管理
     * @return 结果
     */
    public int insertBizJobSwitch(BizJobSwitch bizJobSwitch);

    /**
     * 修改任务开关管理
     * 
     * @param bizJobSwitch 任务开关管理
     * @return 结果
     */
    public int updateBizJobSwitch(BizJobSwitch bizJobSwitch);

    /**
     * 删除任务开关管理
     * 
     * @param id 任务开关管理主键
     * @return 结果
     */
    public int deleteBizJobSwitchById(Long id);

    /**
     * 批量删除任务开关管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizJobSwitchByIds(String[] ids);
}
