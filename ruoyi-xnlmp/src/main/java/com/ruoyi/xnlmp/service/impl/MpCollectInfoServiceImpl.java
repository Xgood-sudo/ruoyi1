package com.ruoyi.xnlmp.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.xnlmp.mapper.MpCollectInfoMapper;
import com.ruoyi.xnlmp.domain.MpCollectInfo;
import com.ruoyi.xnlmp.service.IMpCollectInfoService;
import com.ruoyi.common.core.text.Convert;

/**
 * 收藏信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Service
public class MpCollectInfoServiceImpl implements IMpCollectInfoService 
{
    @Autowired
    private MpCollectInfoMapper mpCollectInfoMapper;

    /**
     * 查询收藏信息
     * 
     * @param id 收藏信息主键
     * @return 收藏信息
     */
    @Override
    public MpCollectInfo selectMpCollectInfoById(Long id)
    {
        return mpCollectInfoMapper.selectMpCollectInfoById(id);
    }

    /**
     * 查询收藏信息列表
     * 
     * @param mpCollectInfo 收藏信息
     * @return 收藏信息
     */
    @Override
    public List<MpCollectInfo> selectMpCollectInfoList(MpCollectInfo mpCollectInfo)
    {
        return mpCollectInfoMapper.selectMpCollectInfoList(mpCollectInfo);
    }

    /**
     * 新增收藏信息
     * 
     * @param mpCollectInfo 收藏信息
     * @return 结果
     */
    @Override
    public int insertMpCollectInfo(MpCollectInfo mpCollectInfo)
    {
        mpCollectInfo.setCreateTime(DateUtils.getNowDate());
        return mpCollectInfoMapper.insertMpCollectInfo(mpCollectInfo);
    }

    /**
     * 修改收藏信息
     * 
     * @param mpCollectInfo 收藏信息
     * @return 结果
     */
    @Override
    public int updateMpCollectInfo(MpCollectInfo mpCollectInfo)
    {
        mpCollectInfo.setUpdateTime(DateUtils.getNowDate());
        return mpCollectInfoMapper.updateMpCollectInfo(mpCollectInfo);
    }

    /**
     * 批量删除收藏信息
     * 
     * @param ids 需要删除的收藏信息主键
     * @return 结果
     */
    @Override
    public int deleteMpCollectInfoByIds(String ids)
    {
        return mpCollectInfoMapper.deleteMpCollectInfoByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除收藏信息信息
     * 
     * @param id 收藏信息主键
     * @return 结果
     */
    @Override
    public int deleteMpCollectInfoById(Long id)
    {
        return mpCollectInfoMapper.deleteMpCollectInfoById(id);
    }

    @Override
    public int deleteMpCollectInfo(MpCollectInfo mpCollectInfo) {
        return mpCollectInfoMapper.deleteMpCollectInfo(mpCollectInfo);
    }
}
