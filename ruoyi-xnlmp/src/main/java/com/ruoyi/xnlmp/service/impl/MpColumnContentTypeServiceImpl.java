package com.ruoyi.xnlmp.service.impl;

import java.util.Collections;
import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.xnlmp.mapper.MpColumnContentTypeMapper;
import com.ruoyi.xnlmp.domain.MpColumnContentType;
import com.ruoyi.xnlmp.service.IMpColumnContentTypeService;
import com.ruoyi.common.core.text.Convert;

/**
 * 栏目分类Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Service
public class MpColumnContentTypeServiceImpl implements IMpColumnContentTypeService 
{
    @Autowired
    private MpColumnContentTypeMapper mpColumnContentTypeMapper;

    /**
     * 查询栏目分类
     * 
     * @param id 栏目分类主键
     * @return 栏目分类
     */
    @Override
    public MpColumnContentType selectMpColumnContentTypeById(Long id)
    {
        return mpColumnContentTypeMapper.selectMpColumnContentTypeById(id);
    }

    /**
     * 查询栏目分类列表
     * 
     * @param mpColumnContentType 栏目分类
     * @return 栏目分类
     */
    @Override
    public List<MpColumnContentType> selectMpColumnContentTypeList(MpColumnContentType mpColumnContentType)
    {
        return mpColumnContentTypeMapper.selectMpColumnContentTypeList(mpColumnContentType);
    }

    /**
     * 新增栏目分类
     * 
     * @param mpColumnContentType 栏目分类
     * @return 结果
     */
    @Override
    public int insertMpColumnContentType(MpColumnContentType mpColumnContentType)
    {
        mpColumnContentType.setCreateTime(DateUtils.getNowDate());
        return mpColumnContentTypeMapper.insertMpColumnContentType(mpColumnContentType);
    }

    /**
     * 修改栏目分类
     * 
     * @param mpColumnContentType 栏目分类
     * @return 结果
     */
    @Override
    public int updateMpColumnContentType(MpColumnContentType mpColumnContentType)
    {
        mpColumnContentType.setUpdateTime(DateUtils.getNowDate());
        return mpColumnContentTypeMapper.updateMpColumnContentType(mpColumnContentType);
    }

    /**
     * 批量删除栏目分类
     * 
     * @param ids 需要删除的栏目分类主键
     * @return 结果
     */
    @Override
    public int deleteMpColumnContentTypeByIds(String ids)
    {
        return mpColumnContentTypeMapper.deleteMpColumnContentTypeByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除栏目分类信息
     * 
     * @param id 栏目分类主键
     * @return 结果
     */
    @Override
    public int deleteMpColumnContentTypeById(Long id)
    {
        return mpColumnContentTypeMapper.deleteMpColumnContentTypeById(id);
    }

    @Override
    public List<MpColumnContentType> selectMpColumnContentTypeListAll() {

        return mpColumnContentTypeMapper.selectMpColumnContentTypeListAll();
    }
}
