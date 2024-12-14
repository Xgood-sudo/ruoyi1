package com.ruoyi.xnlmp.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.xnlmp.mapper.MpCheckInfoMapper;
import com.ruoyi.xnlmp.domain.MpCheckInfo;
import com.ruoyi.xnlmp.service.IMpCheckInfoService;
import com.ruoyi.common.core.text.Convert;

/**
 * 核销Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Service
public class MpCheckInfoServiceImpl implements IMpCheckInfoService 
{
    @Autowired
    private MpCheckInfoMapper mpCheckInfoMapper;

    /**
     * 查询核销
     * 
     * @param id 核销主键
     * @return 核销
     */
    @Override
    public MpCheckInfo selectMpCheckInfoById(Long id)
    {
        return mpCheckInfoMapper.selectMpCheckInfoById(id);
    }

    /**
     * 查询核销列表
     * 
     * @param mpCheckInfo 核销
     * @return 核销
     */
    @Override
    public List<MpCheckInfo> selectMpCheckInfoList(MpCheckInfo mpCheckInfo)
    {
        return mpCheckInfoMapper.selectMpCheckInfoList(mpCheckInfo);
    }

    /**
     * 新增核销
     * 
     * @param mpCheckInfo 核销
     * @return 结果
     */
    @Override
    public int insertMpCheckInfo(MpCheckInfo mpCheckInfo)
    {
        mpCheckInfo.setCreateTime(DateUtils.getNowDate());
        return mpCheckInfoMapper.insertMpCheckInfo(mpCheckInfo);
    }

    /**
     * 修改核销
     * 
     * @param mpCheckInfo 核销
     * @return 结果
     */
    @Override
    public int updateMpCheckInfo(MpCheckInfo mpCheckInfo)
    {
        mpCheckInfo.setUpdateTime(DateUtils.getNowDate());
        return mpCheckInfoMapper.updateMpCheckInfo(mpCheckInfo);
    }

    /**
     * 批量删除核销
     * 
     * @param ids 需要删除的核销主键
     * @return 结果
     */
    @Override
    public int deleteMpCheckInfoByIds(String ids)
    {
        return mpCheckInfoMapper.deleteMpCheckInfoByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除核销信息
     * 
     * @param id 核销主键
     * @return 结果
     */
    @Override
    public int deleteMpCheckInfoById(Long id)
    {
        return mpCheckInfoMapper.deleteMpCheckInfoById(id);
    }
}
