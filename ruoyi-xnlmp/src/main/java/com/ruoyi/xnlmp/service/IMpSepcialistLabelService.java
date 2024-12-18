package com.ruoyi.xnlmp.service;

import com.ruoyi.xnlmp.domain.MpSepcialistLabel;

import java.util.List;

/**
 * 专家标签Service接口
 * 
 * @author ruoyi
 * @date 2024-12-17
 */
public interface IMpSepcialistLabelService 
{
    /**
     * 查询专家标签
     * 
     * @param id 专家标签主键
     * @return 专家标签
     */
    public MpSepcialistLabel selectMpSepcialistLabelById(Long id);

    /**
     * 查询专家标签列表
     * 
     * @param mpSepcialistLabel 专家标签
     * @return 专家标签集合
     */
    public List<MpSepcialistLabel> selectMpSepcialistLabelList(MpSepcialistLabel mpSepcialistLabel);

    /**
     * 新增专家标签
     * 
     * @param mpSepcialistLabel 专家标签
     * @return 结果
     */
    public int insertMpSepcialistLabel(MpSepcialistLabel mpSepcialistLabel);

    /**
     * 修改专家标签
     * 
     * @param mpSepcialistLabel 专家标签
     * @return 结果
     */
    public int updateMpSepcialistLabel(MpSepcialistLabel mpSepcialistLabel);

    /**
     * 批量删除专家标签
     * 
     * @param ids 需要删除的专家标签主键集合
     * @return 结果
     */
    public int deleteMpSepcialistLabelByIds(String ids);

    /**
     * 删除专家标签信息
     * 
     * @param id 专家标签主键
     * @return 结果
     */
    public int deleteMpSepcialistLabelById(Long id);

    Integer deleteMpSepcialistLabelByInfoId(Long id);
}
