package com.ruoyi.xnlmp.service;

import java.util.List;
import com.ruoyi.xnlmp.domain.MpCompanyIntroduction;

/**
 * 公司介绍Service接口
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
public interface IMpCompanyIntroductionService 
{
    /**
     * 查询公司介绍
     * 
     * @param id 公司介绍主键
     * @return 公司介绍
     */
    public MpCompanyIntroduction selectMpCompanyIntroductionById(Long id);

    /**
     * 查询公司介绍列表
     * 
     * @param mpCompanyIntroduction 公司介绍
     * @return 公司介绍集合
     */
    public List<MpCompanyIntroduction> selectMpCompanyIntroductionList(MpCompanyIntroduction mpCompanyIntroduction);

    /**
     * 新增公司介绍
     * 
     * @param mpCompanyIntroduction 公司介绍
     * @return 结果
     */
    public int insertMpCompanyIntroduction(MpCompanyIntroduction mpCompanyIntroduction);

    /**
     * 修改公司介绍
     * 
     * @param mpCompanyIntroduction 公司介绍
     * @return 结果
     */
    public int updateMpCompanyIntroduction(MpCompanyIntroduction mpCompanyIntroduction);

    /**
     * 批量删除公司介绍
     * 
     * @param ids 需要删除的公司介绍主键集合
     * @return 结果
     */
    public int deleteMpCompanyIntroductionByIds(String ids);

    /**
     * 删除公司介绍信息
     * 
     * @param id 公司介绍主键
     * @return 结果
     */
    public int deleteMpCompanyIntroductionById(Long id);
}
