package com.ruoyi.xnlmp.service;

import java.util.List;
import com.ruoyi.xnlmp.domain.MpColumnContentType;

/**
 * 栏目分类Service接口
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
public interface IMpColumnContentTypeService 
{
    /**
     * 查询栏目分类
     * 
     * @param id 栏目分类主键
     * @return 栏目分类
     */
    public MpColumnContentType selectMpColumnContentTypeById(Long id);

    /**
     * 查询栏目分类列表
     * 
     * @param mpColumnContentType 栏目分类
     * @return 栏目分类集合
     */
    public List<MpColumnContentType> selectMpColumnContentTypeList(MpColumnContentType mpColumnContentType);

    /**
     * 新增栏目分类
     * 
     * @param mpColumnContentType 栏目分类
     * @return 结果
     */
    public int insertMpColumnContentType(MpColumnContentType mpColumnContentType);

    /**
     * 修改栏目分类
     * 
     * @param mpColumnContentType 栏目分类
     * @return 结果
     */
    public int updateMpColumnContentType(MpColumnContentType mpColumnContentType);

    /**
     * 批量删除栏目分类
     * 
     * @param ids 需要删除的栏目分类主键集合
     * @return 结果
     */
    public int deleteMpColumnContentTypeByIds(String ids);

    /**
     * 删除栏目分类信息
     * 
     * @param id 栏目分类主键
     * @return 结果
     */
    public int deleteMpColumnContentTypeById(Long id);

    List<MpColumnContentType> selectMpColumnContentTypeListAll();
}
