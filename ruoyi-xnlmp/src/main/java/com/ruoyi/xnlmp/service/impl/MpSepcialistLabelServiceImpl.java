package com.ruoyi.xnlmp.service.impl;

import java.util.List;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.xnlmp.domain.MpSepcialistLabel;
import com.ruoyi.xnlmp.mapper.MpSepcialistLabelMapper;
import com.ruoyi.xnlmp.service.IMpSepcialistLabelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 专家标签Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-12-17
 */
@Service
public class MpSepcialistLabelServiceImpl implements IMpSepcialistLabelService
{
    @Autowired
    private MpSepcialistLabelMapper mpSepcialistLabelMapper;

    /**
     * 查询专家标签
     * 
     * @param id 专家标签主键
     * @return 专家标签
     */
    @Override
    public MpSepcialistLabel selectMpSepcialistLabelById(Long id)
    {
        return mpSepcialistLabelMapper.selectMpSepcialistLabelById(id);
    }

    /**
     * 查询专家标签列表
     * 
     * @param mpSepcialistLabel 专家标签
     * @return 专家标签
     */
    @Override
    public List<MpSepcialistLabel> selectMpSepcialistLabelList(MpSepcialistLabel mpSepcialistLabel)
    {
        return mpSepcialistLabelMapper.selectMpSepcialistLabelList(mpSepcialistLabel);
    }

    /**
     * 新增专家标签
     * 
     * @param mpSepcialistLabel 专家标签
     * @return 结果
     */
    @Override
    public int insertMpSepcialistLabel(MpSepcialistLabel mpSepcialistLabel)
    {
        mpSepcialistLabel.setCreateTime(DateUtils.getNowDate());
        return mpSepcialistLabelMapper.insertMpSepcialistLabel(mpSepcialistLabel);
    }

    /**
     * 修改专家标签
     * 
     * @param mpSepcialistLabel 专家标签
     * @return 结果
     */
    @Override
    public int updateMpSepcialistLabel(MpSepcialistLabel mpSepcialistLabel)
    {
        mpSepcialistLabel.setUpdateTime(DateUtils.getNowDate());
        return mpSepcialistLabelMapper.updateMpSepcialistLabel(mpSepcialistLabel);
    }

    /**
     * 批量删除专家标签
     * 
     * @param ids 需要删除的专家标签主键
     * @return 结果
     */
    @Override
    public int deleteMpSepcialistLabelByIds(String ids)
    {
        return mpSepcialistLabelMapper.deleteMpSepcialistLabelByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除专家标签信息
     * 
     * @param id 专家标签主键
     * @return 结果
     */
    @Override
    public int deleteMpSepcialistLabelById(Long id)
    {
        return mpSepcialistLabelMapper.deleteMpSepcialistLabelById(id);
    }


    @Override
    public Integer deleteMpSepcialistLabelByInfoId(Long id) {
        return mpSepcialistLabelMapper.deleteMpSepcialistLabelByInfoId(id);
    }
}
