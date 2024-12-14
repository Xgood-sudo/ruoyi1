package com.ruoyi.xnlmp.service;

import java.util.List;
import com.ruoyi.xnlmp.domain.MpChargingRules;

/**
 * 收费规则Service接口
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
public interface IMpChargingRulesService 
{
    /**
     * 查询收费规则
     * 
     * @param id 收费规则主键
     * @return 收费规则
     */
    public MpChargingRules selectMpChargingRulesById(Long id);

    /**
     * 查询收费规则列表
     * 
     * @param mpChargingRules 收费规则
     * @return 收费规则集合
     */
    public List<MpChargingRules> selectMpChargingRulesList(MpChargingRules mpChargingRules);

    /**
     * 新增收费规则
     * 
     * @param mpChargingRules 收费规则
     * @return 结果
     */
    public int insertMpChargingRules(MpChargingRules mpChargingRules);

    /**
     * 修改收费规则
     * 
     * @param mpChargingRules 收费规则
     * @return 结果
     */
    public int updateMpChargingRules(MpChargingRules mpChargingRules);

    /**
     * 批量删除收费规则
     * 
     * @param ids 需要删除的收费规则主键集合
     * @return 结果
     */
    public int deleteMpChargingRulesByIds(String ids);

    /**
     * 删除收费规则信息
     * 
     * @param id 收费规则主键
     * @return 结果
     */
    public int deleteMpChargingRulesById(Long id);
}
