package com.ruoyi.xnlmp.service;

import com.ruoyi.xnlmp.domain.MpIndexTopCarousel;

import java.util.List;

/**
 * 首页轮播图Service接口
 * 
 * @author ruoyi
 * @date 2025-01-05
 */
public interface IMpIndexTopCarouselService 
{
    /**
     * 查询首页轮播图
     * 
     * @param id 首页轮播图主键
     * @return 首页轮播图
     */
    public MpIndexTopCarousel selectMpIndexTopCarouselById(Long id);

    /**
     * 查询首页轮播图列表
     * 
     * @param mpIndexTopCarousel 首页轮播图
     * @return 首页轮播图集合
     */
    public List<MpIndexTopCarousel> selectMpIndexTopCarouselList(MpIndexTopCarousel mpIndexTopCarousel);

    /**
     * 新增首页轮播图
     * 
     * @param mpIndexTopCarousel 首页轮播图
     * @return 结果
     */
    public int insertMpIndexTopCarousel(MpIndexTopCarousel mpIndexTopCarousel);

    /**
     * 修改首页轮播图
     * 
     * @param mpIndexTopCarousel 首页轮播图
     * @return 结果
     */
    public int updateMpIndexTopCarousel(MpIndexTopCarousel mpIndexTopCarousel);

    /**
     * 批量删除首页轮播图
     * 
     * @param ids 需要删除的首页轮播图主键集合
     * @return 结果
     */
    public int deleteMpIndexTopCarouselByIds(String ids);

    /**
     * 删除首页轮播图信息
     * 
     * @param id 首页轮播图主键
     * @return 结果
     */
    public int deleteMpIndexTopCarouselById(Long id);
}
