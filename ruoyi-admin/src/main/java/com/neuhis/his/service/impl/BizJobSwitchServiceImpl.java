package com.neuhis.his.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neuhis.his.mapper.BizJobSwitchMapper;
import com.neuhis.his.domain.entity.BizJobSwitch;
import com.neuhis.his.service.IBizJobSwitchService;
import com.ruoyi.common.core.text.Convert;

/**
 * 任务开关管理Service业务层处理
 * 
 * @author zhangbin
 * @date 2024-05-10
 */
@Service
public class BizJobSwitchServiceImpl implements IBizJobSwitchService 
{
    @Autowired
    private BizJobSwitchMapper bizJobSwitchMapper;

    /**
     * 查询任务开关管理
     * 
     * @param id 任务开关管理主键
     * @return 任务开关管理
     */
    @Override
    public BizJobSwitch selectBizJobSwitchById(Long id)
    {
        return bizJobSwitchMapper.selectBizJobSwitchById(id);
    }

    /**
     * 查询任务开关管理列表
     * 
     * @param bizJobSwitch 任务开关管理
     * @return 任务开关管理
     */
    @Override
    public List<BizJobSwitch> selectBizJobSwitchList(BizJobSwitch bizJobSwitch)
    {
        return bizJobSwitchMapper.selectBizJobSwitchList(bizJobSwitch);
    }

    /**
     * 新增任务开关管理
     * 
     * @param bizJobSwitch 任务开关管理
     * @return 结果
     */
    @Override
    public int insertBizJobSwitch(BizJobSwitch bizJobSwitch)
    {
        bizJobSwitch.setCreateTime(DateUtils.getNowDate());
        return bizJobSwitchMapper.insertBizJobSwitch(bizJobSwitch);
    }

    /**
     * 修改任务开关管理
     * 
     * @param bizJobSwitch 任务开关管理
     * @return 结果
     */
    @Override
    public int updateBizJobSwitch(BizJobSwitch bizJobSwitch)
    {
        return bizJobSwitchMapper.updateBizJobSwitch(bizJobSwitch);
    }

    /**
     * 批量删除任务开关管理
     * 
     * @param ids 需要删除的任务开关管理主键
     * @return 结果
     */
    @Override
    public int deleteBizJobSwitchByIds(String ids)
    {
        return bizJobSwitchMapper.deleteBizJobSwitchByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除任务开关管理信息
     * 
     * @param id 任务开关管理主键
     * @return 结果
     */
    @Override
    public int deleteBizJobSwitchById(Long id)
    {
        return bizJobSwitchMapper.deleteBizJobSwitchById(id);
    }
}
