package com.ruoyi.xnlmp.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.xnlmp.service.IMpFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.xnlmp.mapper.MpProductInfoMapper;
import com.ruoyi.xnlmp.domain.MpProductInfo;
import com.ruoyi.xnlmp.service.IMpProductInfoService;
import com.ruoyi.common.core.text.Convert;
import org.springframework.transaction.annotation.Transactional;

/**
 * 产品信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Service
public class MpProductInfoServiceImpl implements IMpProductInfoService 
{
    @Autowired
    private MpProductInfoMapper mpProductInfoMapper;

    @Autowired
    private IMpFileService mpFileServiceImpl;
    /**
     * 查询产品信息
     * 
     * @param id 产品信息主键
     * @return 产品信息
     */
    @Override
    public MpProductInfo selectMpProductInfoById(Long id)
    {
        return mpProductInfoMapper.selectMpProductInfoById(id);
    }

    /**
     * 查询产品信息列表
     * 
     * @param mpProductInfo 产品信息
     * @return 产品信息
     */
    @Override
    public List<MpProductInfo> selectMpProductInfoList(MpProductInfo mpProductInfo)
    {
        return mpProductInfoMapper.selectMpProductInfoList(mpProductInfo);
    }

    /**
     * 新增产品信息
     * 
     * @param mpProductInfo 产品信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertMpProductInfo(MpProductInfo mpProductInfo)
    {
        mpProductInfo.setCreateTime(DateUtils.getNowDate());
        int row = mpProductInfoMapper.insertMpProductInfo(mpProductInfo);
        mpFileServiceImpl.insertMpFiles(mpProductInfo);
        return row;
    }

    /**
     * 修改产品信息
     * 
     * @param mpProductInfo 产品信息
     * @return 结果
     */
    @Override
    public int updateMpProductInfo(MpProductInfo mpProductInfo)
    {
        mpProductInfo.setUpdateTime(DateUtils.getNowDate());
        return mpProductInfoMapper.updateMpProductInfo(mpProductInfo);
    }

    /**
     * 批量删除产品信息
     * 
     * @param ids 需要删除的产品信息主键
     * @return 结果
     */
    @Override
    public int deleteMpProductInfoByIds(String ids)
    {
        return mpProductInfoMapper.deleteMpProductInfoByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除产品信息信息
     * 
     * @param id 产品信息主键
     * @return 结果
     */
    @Override
    public int deleteMpProductInfoById(Long id)
    {
        return mpProductInfoMapper.deleteMpProductInfoById(id);
    }
}
