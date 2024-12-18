package com.ruoyi.xnlmp.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.xnlmp.domain.MpSepcialistLabel;
import com.ruoyi.xnlmp.service.IMpSepcialistLabelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.xnlmp.mapper.MpSpecialistInfoMapper;
import com.ruoyi.xnlmp.domain.MpSpecialistInfo;
import com.ruoyi.xnlmp.service.IMpSpecialistInfoService;
import com.ruoyi.common.core.text.Convert;
import org.springframework.transaction.annotation.Transactional;

/**
 * 专家信息Service业务层处理
 *
 * @author ruoyi
 * @date 2024-12-14
 */
@Service
public class MpSpecialistInfoServiceImpl implements IMpSpecialistInfoService {
    @Autowired
    private MpSpecialistInfoMapper mpSpecialistInfoMapper;
    @Autowired
    private IMpSepcialistLabelService mpSepcialistLabelServiceImpl;

    /**
     * 查询专家信息
     *
     * @param id 专家信息主键
     * @return 专家信息
     */
    @Override
    public MpSpecialistInfo selectMpSpecialistInfoById(Long id) {
        return mpSpecialistInfoMapper.selectMpSpecialistInfoById(id);
    }

    /**
     * 查询专家信息列表
     *
     * @param mpSpecialistInfo 专家信息
     * @return 专家信息
     */
    @Override
    public List<MpSpecialistInfo> selectMpSpecialistInfoList(MpSpecialistInfo mpSpecialistInfo) {
        return mpSpecialistInfoMapper.selectMpSpecialistInfoList(mpSpecialistInfo);
    }

    /**
     * 新增专家信息
     *
     * @param mpSpecialistInfo 专家信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertMpSpecialistInfo(MpSpecialistInfo mpSpecialistInfo) {
        mpSpecialistInfo.setCreateTime(DateUtils.getNowDate());
        String[] split = mpSpecialistInfo.getTag().split(",");
        int insert = mpSpecialistInfoMapper.insertMpSpecialistInfo(mpSpecialistInfo);
        if (insert > 0 ){
            for(int i = 0 ; i < split.length ; i++){
                MpSepcialistLabel label = new MpSepcialistLabel();
                label.setSepcialistInfoId(mpSpecialistInfo.getId());
                label.setSepcialistLabelId(split[i]);
                label.setCreateTime(DateUtils.getNowDate());
                mpSepcialistLabelServiceImpl.insertMpSepcialistLabel(label);
            }
        }
        return  insert;
    }

    /**
     * 修改专家信息
     *
     * @param mpSpecialistInfo 专家信息
     * @return 结果
     */
    @Override
    public int updateMpSpecialistInfo(MpSpecialistInfo mpSpecialistInfo) {
        String[] split = mpSpecialistInfo.getTag().split(",");
        mpSpecialistInfo.setUpateTime(DateUtils.getNowDate());
        int update  = mpSpecialistInfoMapper.updateMpSpecialistInfo(mpSpecialistInfo);
        if (update > 0 ){
            mpSepcialistLabelServiceImpl.deleteMpSepcialistLabelByInfoId(mpSpecialistInfo.getId());
            for(int i = 0 ; i < split.length ; i++){
                MpSepcialistLabel label = new MpSepcialistLabel();
                label.setSepcialistInfoId(mpSpecialistInfo.getId());
                label.setSepcialistLabelId(split[i]);
                label.setCreateTime(DateUtils.getNowDate());
                mpSepcialistLabelServiceImpl.insertMpSepcialistLabel(label);
            }
        }
        return update;
    }

    /**
     * 批量删除专家信息
     *
     * @param ids 需要删除的专家信息主键
     * @return 结果
     */
    @Override
    public int deleteMpSpecialistInfoByIds(String ids) {
        return mpSpecialistInfoMapper.deleteMpSpecialistInfoByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除专家信息信息
     *
     * @param id 专家信息主键
     * @return 结果
     */
    @Override
    public int deleteMpSpecialistInfoById(Long id) {
        return mpSpecialistInfoMapper.deleteMpSpecialistInfoById(id);
    }
}
