package com.ruoyi.xnlmp.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.xnlmp.mapper.MpMembershipLevelMapper;
import com.ruoyi.xnlmp.domain.MpMembershipLevel;
import com.ruoyi.xnlmp.service.IMpMembershipLevelService;
import com.ruoyi.common.core.text.Convert;

/**
 * 会员等级Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Service
public class MpMembershipLevelServiceImpl implements IMpMembershipLevelService 
{
    @Autowired
    private MpMembershipLevelMapper mpMembershipLevelMapper;

    /**
     * 查询会员等级
     * 
     * @param id 会员等级主键
     * @return 会员等级
     */
    @Override
    public MpMembershipLevel selectMpMembershipLevelById(Long id)
    {
        return mpMembershipLevelMapper.selectMpMembershipLevelById(id);
    }

    /**
     * 查询会员等级列表
     * 
     * @param mpMembershipLevel 会员等级
     * @return 会员等级
     */
    @Override
    public List<MpMembershipLevel> selectMpMembershipLevelList(MpMembershipLevel mpMembershipLevel)
    {
        return mpMembershipLevelMapper.selectMpMembershipLevelList(mpMembershipLevel);
    }

    /**
     * 新增会员等级
     * 
     * @param mpMembershipLevel 会员等级
     * @return 结果
     */
    @Override
    public int insertMpMembershipLevel(MpMembershipLevel mpMembershipLevel)
    {
        mpMembershipLevel.setCreateTime(DateUtils.getNowDate());
        return mpMembershipLevelMapper.insertMpMembershipLevel(mpMembershipLevel);
    }

    /**
     * 修改会员等级
     * 
     * @param mpMembershipLevel 会员等级
     * @return 结果
     */
    @Override
    public int updateMpMembershipLevel(MpMembershipLevel mpMembershipLevel)
    {
        return mpMembershipLevelMapper.updateMpMembershipLevel(mpMembershipLevel);
    }

    /**
     * 批量删除会员等级
     * 
     * @param ids 需要删除的会员等级主键
     * @return 结果
     */
    @Override
    public int deleteMpMembershipLevelByIds(String ids)
    {
        return mpMembershipLevelMapper.deleteMpMembershipLevelByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除会员等级信息
     * 
     * @param id 会员等级主键
     * @return 结果
     */
    @Override
    public int deleteMpMembershipLevelById(Long id)
    {
        return mpMembershipLevelMapper.deleteMpMembershipLevelById(id);
    }
}
