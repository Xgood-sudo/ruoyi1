package com.ruoyi.xnlmp.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.xnlmp.domain.MpIndexTopCarousel;
import com.ruoyi.xnlmp.mapper.MpIndexTopCarouselMapper;
import com.ruoyi.xnlmp.service.IMpIndexTopCarouselService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;

/**
 * 首页轮播图Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-01-05
 */
@Service
public class MpIndexTopCarouselServiceImpl implements IMpIndexTopCarouselService
{
    @Autowired
    private MpIndexTopCarouselMapper mpIndexTopCarouselMapper;

    /**
     * 查询首页轮播图
     * 
     * @param id 首页轮播图主键
     * @return 首页轮播图
     */
    @Override
    public MpIndexTopCarousel selectMpIndexTopCarouselById(Long id)
    {
        return mpIndexTopCarouselMapper.selectMpIndexTopCarouselById(id);
    }

    /**
     * 查询首页轮播图列表
     * 
     * @param mpIndexTopCarousel 首页轮播图
     * @return 首页轮播图
     */
    @Override
    public List<MpIndexTopCarousel> selectMpIndexTopCarouselList(MpIndexTopCarousel mpIndexTopCarousel)
    {
        return mpIndexTopCarouselMapper.selectMpIndexTopCarouselList(mpIndexTopCarousel);
    }

    /**
     * 新增首页轮播图
     * 
     * @param mpIndexTopCarousel 首页轮播图
     * @return 结果
     */
    @Override
    public int insertMpIndexTopCarousel(MpIndexTopCarousel mpIndexTopCarousel)
    {
        mpIndexTopCarousel.setCreateTime(DateUtils.getNowDate());
        return mpIndexTopCarouselMapper.insertMpIndexTopCarousel(mpIndexTopCarousel);
    }

    /**
     * 修改首页轮播图
     * 
     * @param mpIndexTopCarousel 首页轮播图
     * @return 结果
     */
    @Override
    public int updateMpIndexTopCarousel(MpIndexTopCarousel mpIndexTopCarousel)
    {
        mpIndexTopCarousel.setUpdateTime(DateUtils.getNowDate());
        return mpIndexTopCarouselMapper.updateMpIndexTopCarousel(mpIndexTopCarousel);
    }

    /**
     * 批量删除首页轮播图
     * 
     * @param ids 需要删除的首页轮播图主键
     * @return 结果
     */
    @Override
    public int deleteMpIndexTopCarouselByIds(String ids)
    {
        return mpIndexTopCarouselMapper.deleteMpIndexTopCarouselByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除首页轮播图信息
     * 
     * @param id 首页轮播图主键
     * @return 结果
     */
    @Override
    public int deleteMpIndexTopCarouselById(Long id)
    {
        return mpIndexTopCarouselMapper.deleteMpIndexTopCarouselById(id);
    }
}
