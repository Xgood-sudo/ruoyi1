package com.ruoyi.xnlmp.service.impl;

import java.util.Collections;
import java.util.List;

import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.xnlmp.mapper.MpColumnContentMapper;
import com.ruoyi.xnlmp.domain.MpColumnContent;
import com.ruoyi.xnlmp.service.IMpColumnContentService;
import com.ruoyi.common.core.text.Convert;

/**
 * 栏目内容Service业务层处理
 *
 * @author ruoyi
 * @date 2024-12-14
 */
@Service
public class MpColumnContentServiceImpl implements IMpColumnContentService {
    @Autowired
    private MpColumnContentMapper mpColumnContentMapper;

    /**
     * 查询栏目内容
     *
     * @param id 栏目内容主键
     * @return 栏目内容
     */
    @Override
    public MpColumnContent selectMpColumnContentById(Long id) {
        return mpColumnContentMapper.selectMpColumnContentById(id);
    }

    /**
     * 查询栏目内容列表
     *
     * @param mpColumnContent 栏目内容
     * @return 栏目内容
     */
    @Override
    public List<MpColumnContent> selectMpColumnContentList(MpColumnContent mpColumnContent) {
        return mpColumnContentMapper.selectMpColumnContentList(mpColumnContent);
    }

    /**
     * 新增栏目内容
     *
     * @param mpColumnContent 栏目内容
     * @return 结果
     */
    @Override
    public int insertMpColumnContent(MpColumnContent mpColumnContent) {
        mpColumnContent.setCreateTime(DateUtils.getNowDate());
        return mpColumnContentMapper.insertMpColumnContent(mpColumnContent);
    }

    /**
     * 修改栏目内容
     *
     * @param mpColumnContent 栏目内容
     * @return 结果
     */
    @Override
    public int updateMpColumnContent(MpColumnContent mpColumnContent) {
        mpColumnContent.setUpdateTime(DateUtils.getNowDate());
        return mpColumnContentMapper.updateMpColumnContent(mpColumnContent);
    }

    /**
     * 批量删除栏目内容
     *
     * @param ids 需要删除的栏目内容主键
     * @return 结果
     */
    @Override
    public int deleteMpColumnContentByIds(String ids) {
        return mpColumnContentMapper.deleteMpColumnContentByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除栏目内容信息
     *
     * @param id 栏目内容主键
     * @return 结果
     */
    @Override
    public int deleteMpColumnContentById(Long id) {
        return mpColumnContentMapper.deleteMpColumnContentById(id);
    }

    @Override
    public List<MpColumnContent> mpList(MpColumnContent mpColumnContent) {
        mpColumnContent.setType(6L);
        return mpColumnContentMapper.selectMpColumnContentList(mpColumnContent);
    }
}
