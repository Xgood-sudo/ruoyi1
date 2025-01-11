package com.ruoyi.xnlmp.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.xnlmp.mapper.MpRechargeConsumptionRecordMapper;
import com.ruoyi.xnlmp.domain.MpRechargeConsumptionRecord;
import com.ruoyi.xnlmp.service.IMpRechargeConsumptionRecordService;
import com.ruoyi.common.core.text.Convert;

/**
 * 充值、消费记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Service
public class MpRechargeConsumptionRecordServiceImpl implements IMpRechargeConsumptionRecordService 
{
    @Autowired
    private MpRechargeConsumptionRecordMapper mpRechargeConsumptionRecordMapper;

    /**
     * 查询充值、消费记录
     * 
     * @param id 充值、消费记录主键
     * @return 充值、消费记录
     */
    @Override
    public MpRechargeConsumptionRecord selectMpRechargeConsumptionRecordById(Long id)
    {
        return mpRechargeConsumptionRecordMapper.selectMpRechargeConsumptionRecordById(id);
    }

    /**
     * 查询充值、消费记录列表
     * 
     * @param mpRechargeConsumptionRecord 充值、消费记录
     * @return 充值、消费记录
     */
    @Override
    public List<MpRechargeConsumptionRecord> selectMpRechargeConsumptionRecordList(MpRechargeConsumptionRecord mpRechargeConsumptionRecord)
    {
        return mpRechargeConsumptionRecordMapper.selectMpRechargeConsumptionRecordList(mpRechargeConsumptionRecord);
    }


    @Override
    public MpRechargeConsumptionRecord selectMpRechargeConsumptionRecordByUserId(MpRechargeConsumptionRecord mpRechargeConsumptionRecord) {
        return mpRechargeConsumptionRecordMapper.selectMpRechargeConsumptionRecordByUserId(mpRechargeConsumptionRecord);
    }

    /**
     * 新增充值、消费记录
     * 
     * @param mpRechargeConsumptionRecord 充值、消费记录
     * @return 结果
     */
    @Override
    public int insertMpRechargeConsumptionRecord(MpRechargeConsumptionRecord mpRechargeConsumptionRecord)
    {
        mpRechargeConsumptionRecord.setCreateTime(DateUtils.getNowDate());
        return mpRechargeConsumptionRecordMapper.insertMpRechargeConsumptionRecord(mpRechargeConsumptionRecord);
    }

    /**
     * 修改充值、消费记录
     * 
     * @param mpRechargeConsumptionRecord 充值、消费记录
     * @return 结果
     */
    @Override
    public int updateMpRechargeConsumptionRecord(MpRechargeConsumptionRecord mpRechargeConsumptionRecord)
    {
        mpRechargeConsumptionRecord.setUpdateTime(DateUtils.getNowDate());
        return mpRechargeConsumptionRecordMapper.updateMpRechargeConsumptionRecord(mpRechargeConsumptionRecord);
    }

    /**
     * 批量删除充值、消费记录
     * 
     * @param ids 需要删除的充值、消费记录主键
     * @return 结果
     */
    @Override
    public int deleteMpRechargeConsumptionRecordByIds(String ids)
    {
        return mpRechargeConsumptionRecordMapper.deleteMpRechargeConsumptionRecordByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除充值、消费记录信息
     * 
     * @param id 充值、消费记录主键
     * @return 结果
     */
    @Override
    public int deleteMpRechargeConsumptionRecordById(Long id)
    {
        return mpRechargeConsumptionRecordMapper.deleteMpRechargeConsumptionRecordById(id);
    }
}
