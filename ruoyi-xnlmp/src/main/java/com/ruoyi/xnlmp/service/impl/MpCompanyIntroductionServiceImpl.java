package com.ruoyi.xnlmp.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.xnlmp.mapper.MpCompanyIntroductionMapper;
import com.ruoyi.xnlmp.domain.MpCompanyIntroduction;
import com.ruoyi.xnlmp.service.IMpCompanyIntroductionService;
import com.ruoyi.common.core.text.Convert;

/**
 * 公司介绍Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Service
public class MpCompanyIntroductionServiceImpl implements IMpCompanyIntroductionService 
{
    @Autowired
    private MpCompanyIntroductionMapper mpCompanyIntroductionMapper;

    /**
     * 查询公司介绍
     * 
     * @param id 公司介绍主键
     * @return 公司介绍
     */
    @Override
    public MpCompanyIntroduction selectMpCompanyIntroductionById(Long id)
    {
        return mpCompanyIntroductionMapper.selectMpCompanyIntroductionById(id);
    }

    /**
     * 查询公司介绍列表
     * 
     * @param mpCompanyIntroduction 公司介绍
     * @return 公司介绍
     */
    @Override
    public List<MpCompanyIntroduction> selectMpCompanyIntroductionList(MpCompanyIntroduction mpCompanyIntroduction)
    {
        return mpCompanyIntroductionMapper.selectMpCompanyIntroductionList(mpCompanyIntroduction);
    }

    /**
     * 新增公司介绍
     * 
     * @param mpCompanyIntroduction 公司介绍
     * @return 结果
     */
    @Override
    public int insertMpCompanyIntroduction(MpCompanyIntroduction mpCompanyIntroduction)
    {
        mpCompanyIntroduction.setCreateTime(DateUtils.getNowDate());
        return mpCompanyIntroductionMapper.insertMpCompanyIntroduction(mpCompanyIntroduction);
    }

    /**
     * 修改公司介绍
     * 
     * @param mpCompanyIntroduction 公司介绍
     * @return 结果
     */
    @Override
    public int updateMpCompanyIntroduction(MpCompanyIntroduction mpCompanyIntroduction)
    {
        mpCompanyIntroduction.setUpdateTime(DateUtils.getNowDate());
        return mpCompanyIntroductionMapper.updateMpCompanyIntroduction(mpCompanyIntroduction);
    }

    /**
     * 批量删除公司介绍
     * 
     * @param ids 需要删除的公司介绍主键
     * @return 结果
     */
    @Override
    public int deleteMpCompanyIntroductionByIds(String ids)
    {
        return mpCompanyIntroductionMapper.deleteMpCompanyIntroductionByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除公司介绍信息
     * 
     * @param id 公司介绍主键
     * @return 结果
     */
    @Override
    public int deleteMpCompanyIntroductionById(Long id)
    {
        return mpCompanyIntroductionMapper.deleteMpCompanyIntroductionById(id);
    }
}
