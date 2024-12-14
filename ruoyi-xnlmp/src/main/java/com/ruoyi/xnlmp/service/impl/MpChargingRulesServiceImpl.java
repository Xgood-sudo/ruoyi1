package com.ruoyi.xnlmp.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.xnlmp.mapper.MpChargingRulesMapper;
import com.ruoyi.xnlmp.domain.MpChargingRules;
import com.ruoyi.xnlmp.service.IMpChargingRulesService;
import com.ruoyi.common.core.text.Convert;

/**
 * 收费规则Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Service
public class MpChargingRulesServiceImpl implements IMpChargingRulesService 
{
    @Autowired
    private MpChargingRulesMapper mpChargingRulesMapper;

    /**
     * 查询收费规则
     * 
     * @param id 收费规则主键
     * @return 收费规则
     */
    @Override
    public MpChargingRules selectMpChargingRulesById(Long id)
    {
        return mpChargingRulesMapper.selectMpChargingRulesById(id);
    }

    /**
     * 查询收费规则列表
     * 
     * @param mpChargingRules 收费规则
     * @return 收费规则
     */
    @Override
    public List<MpChargingRules> selectMpChargingRulesList(MpChargingRules mpChargingRules)
    {
        return mpChargingRulesMapper.selectMpChargingRulesList(mpChargingRules);
    }

    /**
     * 新增收费规则
     * 
     * @param mpChargingRules 收费规则
     * @return 结果
     */
    @Override
    public int insertMpChargingRules(MpChargingRules mpChargingRules)
    {
        mpChargingRules.setCreateTime(DateUtils.getNowDate());
        return mpChargingRulesMapper.insertMpChargingRules(mpChargingRules);
    }

    /**
     * 修改收费规则
     * 
     * @param mpChargingRules 收费规则
     * @return 结果
     */
    @Override
    public int updateMpChargingRules(MpChargingRules mpChargingRules)
    {
        mpChargingRules.setUpdateTime(DateUtils.getNowDate());
        return mpChargingRulesMapper.updateMpChargingRules(mpChargingRules);
    }

    /**
     * 批量删除收费规则
     * 
     * @param ids 需要删除的收费规则主键
     * @return 结果
     */
    @Override
    public int deleteMpChargingRulesByIds(String ids)
    {
        return mpChargingRulesMapper.deleteMpChargingRulesByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除收费规则信息
     * 
     * @param id 收费规则主键
     * @return 结果
     */
    @Override
    public int deleteMpChargingRulesById(Long id)
    {
        return mpChargingRulesMapper.deleteMpChargingRulesById(id);
    }
}
