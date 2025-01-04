package com.ruoyi.xnlmp.service;

import java.util.List;
import com.ruoyi.xnlmp.domain.MpColumnContent;

/**
 * 栏目内容Service接口
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
public interface IMpColumnContentService 
{
    /**
     * 查询栏目内容
     * 
     * @param id 栏目内容主键
     * @return 栏目内容
     */
    public MpColumnContent selectMpColumnContentById(Long id);

    /**
     * 查询栏目内容列表
     * 
     * @param mpColumnContent 栏目内容
     * @return 栏目内容集合
     */
    public List<MpColumnContent> selectMpColumnContentList(MpColumnContent mpColumnContent);

    /**
     * 新增栏目内容
     * 
     * @param mpColumnContent 栏目内容
     * @return 结果
     */
    public int insertMpColumnContent(MpColumnContent mpColumnContent);

    /**
     * 修改栏目内容
     * 
     * @param mpColumnContent 栏目内容
     * @return 结果
     */
    public int updateMpColumnContent(MpColumnContent mpColumnContent);

    /**
     * 批量删除栏目内容
     * 
     * @param ids 需要删除的栏目内容主键集合
     * @return 结果
     */
    public int deleteMpColumnContentByIds(String ids);

    /**
     * 删除栏目内容信息
     * 
     * @param id 栏目内容主键
     * @return 结果
     */
    public int deleteMpColumnContentById(Long id);

    /**
     * 核心产品
     * @param mpColumnContent
     * @return
     */
    List<MpColumnContent> mpList(MpColumnContent mpColumnContent);
}
