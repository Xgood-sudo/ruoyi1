package com.ruoyi.xnlmp.service;

import java.util.List;
import com.ruoyi.xnlmp.domain.MpMembershipLevel;

/**
 * 会员等级Service接口
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
public interface IMpMembershipLevelService 
{
    /**
     * 查询会员等级
     * 
     * @param id 会员等级主键
     * @return 会员等级
     */
    public MpMembershipLevel selectMpMembershipLevelById(Long id);

    /**
     * 查询会员等级列表
     * 
     * @param mpMembershipLevel 会员等级
     * @return 会员等级集合
     */
    public List<MpMembershipLevel> selectMpMembershipLevelList(MpMembershipLevel mpMembershipLevel);

    /**
     * 新增会员等级
     * 
     * @param mpMembershipLevel 会员等级
     * @return 结果
     */
    public int insertMpMembershipLevel(MpMembershipLevel mpMembershipLevel);

    /**
     * 修改会员等级
     * 
     * @param mpMembershipLevel 会员等级
     * @return 结果
     */
    public int updateMpMembershipLevel(MpMembershipLevel mpMembershipLevel);

    /**
     * 批量删除会员等级
     * 
     * @param ids 需要删除的会员等级主键集合
     * @return 结果
     */
    public int deleteMpMembershipLevelByIds(String ids);

    /**
     * 删除会员等级信息
     * 
     * @param id 会员等级主键
     * @return 结果
     */
    public int deleteMpMembershipLevelById(Long id);
}
