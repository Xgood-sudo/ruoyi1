package com.ruoyi.xnlmp.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.xnlmp.mapper.MpVipMapper;
import com.ruoyi.xnlmp.domain.MpVip;
import com.ruoyi.xnlmp.service.IMpVipService;
import com.ruoyi.common.core.text.Convert;

/**
 * 会费管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Service
public class MpVipServiceImpl implements IMpVipService 
{
    @Autowired
    private MpVipMapper mpVipMapper;

    /**
     * 查询会费管理
     * 
     * @param id 会费管理主键
     * @return 会费管理
     */
    @Override
    public MpVip selectMpVipById(Long id)
    {
        return mpVipMapper.selectMpVipById(id);
    }

    /**
     * 查询会费管理列表
     * 
     * @param mpVip 会费管理
     * @return 会费管理
     */
    @Override
    public List<MpVip> selectMpVipList(MpVip mpVip)
    {
        return mpVipMapper.selectMpVipList(mpVip);
    }

    /**
     * 新增会费管理
     * 
     * @param mpVip 会费管理
     * @return 结果
     */
    @Override
    public int insertMpVip(MpVip mpVip)
    {
        mpVip.setCreateTime(DateUtils.getNowDate());
        return mpVipMapper.insertMpVip(mpVip);
    }

    /**
     * 修改会费管理
     * 
     * @param mpVip 会费管理
     * @return 结果
     */
    @Override
    public int updateMpVip(MpVip mpVip)
    {
        mpVip.setUpdateTime(DateUtils.getNowDate());
        return mpVipMapper.updateMpVip(mpVip);
    }

    /**
     * 批量删除会费管理
     * 
     * @param ids 需要删除的会费管理主键
     * @return 结果
     */
    @Override
    public int deleteMpVipByIds(String ids)
    {
        return mpVipMapper.deleteMpVipByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除会费管理信息
     * 
     * @param id 会费管理主键
     * @return 结果
     */
    @Override
    public int deleteMpVipById(Long id)
    {
        return mpVipMapper.deleteMpVipById(id);
    }
}
