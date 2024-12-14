package com.ruoyi.xnlmp.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.xnlmp.mapper.MpMemberMapper;
import com.ruoyi.xnlmp.domain.MpMember;
import com.ruoyi.xnlmp.service.IMpMemberService;
import com.ruoyi.common.core.text.Convert;

/**
 * 会员Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Service
public class MpMemberServiceImpl implements IMpMemberService 
{
    @Autowired
    private MpMemberMapper mpMemberMapper;

    /**
     * 查询会员
     * 
     * @param id 会员主键
     * @return 会员
     */
    @Override
    public MpMember selectMpMemberById(Long id)
    {
        return mpMemberMapper.selectMpMemberById(id);
    }

    /**
     * 查询会员列表
     * 
     * @param mpMember 会员
     * @return 会员
     */
    @Override
    public List<MpMember> selectMpMemberList(MpMember mpMember)
    {
        return mpMemberMapper.selectMpMemberList(mpMember);
    }

    /**
     * 新增会员
     * 
     * @param mpMember 会员
     * @return 结果
     */
    @Override
    public int insertMpMember(MpMember mpMember)
    {
        mpMember.setCreateTime(DateUtils.getNowDate());
        return mpMemberMapper.insertMpMember(mpMember);
    }

    /**
     * 修改会员
     * 
     * @param mpMember 会员
     * @return 结果
     */
    @Override
    public int updateMpMember(MpMember mpMember)
    {
        mpMember.setUpdateTime(DateUtils.getNowDate());
        return mpMemberMapper.updateMpMember(mpMember);
    }

    /**
     * 批量删除会员
     * 
     * @param ids 需要删除的会员主键
     * @return 结果
     */
    @Override
    public int deleteMpMemberByIds(String ids)
    {
        return mpMemberMapper.deleteMpMemberByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除会员信息
     * 
     * @param id 会员主键
     * @return 结果
     */
    @Override
    public int deleteMpMemberById(Long id)
    {
        return mpMemberMapper.deleteMpMemberById(id);
    }
}
