package com.ruoyi.xnlmp.service;

import java.util.List;
import com.ruoyi.xnlmp.domain.MpVip;

/**
 * 会费管理Service接口
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
public interface IMpVipService 
{
    /**
     * 查询会费管理
     * 
     * @param id 会费管理主键
     * @return 会费管理
     */
    public MpVip selectMpVipById(Long id);

    /**
     * 查询会费管理列表
     * 
     * @param mpVip 会费管理
     * @return 会费管理集合
     */
    public List<MpVip> selectMpVipList(MpVip mpVip);

    /**
     * 新增会费管理
     * 
     * @param mpVip 会费管理
     * @return 结果
     */
    public int insertMpVip(MpVip mpVip);

    /**
     * 修改会费管理
     * 
     * @param mpVip 会费管理
     * @return 结果
     */
    public int updateMpVip(MpVip mpVip);

    /**
     * 批量删除会费管理
     * 
     * @param ids 需要删除的会费管理主键集合
     * @return 结果
     */
    public int deleteMpVipByIds(String ids);

    /**
     * 删除会费管理信息
     * 
     * @param id 会费管理主键
     * @return 结果
     */
    public int deleteMpVipById(Long id);
}
