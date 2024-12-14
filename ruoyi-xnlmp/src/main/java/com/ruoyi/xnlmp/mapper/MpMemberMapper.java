package com.ruoyi.xnlmp.mapper;

import java.util.List;
import com.ruoyi.xnlmp.domain.MpMember;

/**
 * 会员Mapper接口
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
public interface MpMemberMapper 
{
    /**
     * 查询会员
     * 
     * @param id 会员主键
     * @return 会员
     */
    public MpMember selectMpMemberById(Long id);

    /**
     * 查询会员列表
     * 
     * @param mpMember 会员
     * @return 会员集合
     */
    public List<MpMember> selectMpMemberList(MpMember mpMember);

    /**
     * 新增会员
     * 
     * @param mpMember 会员
     * @return 结果
     */
    public int insertMpMember(MpMember mpMember);

    /**
     * 修改会员
     * 
     * @param mpMember 会员
     * @return 结果
     */
    public int updateMpMember(MpMember mpMember);

    /**
     * 删除会员
     * 
     * @param id 会员主键
     * @return 结果
     */
    public int deleteMpMemberById(Long id);

    /**
     * 批量删除会员
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMpMemberByIds(String[] ids);
}
