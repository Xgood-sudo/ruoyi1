package com.ruoyi.xnlmp.mapper;

import java.util.List;
import com.ruoyi.xnlmp.domain.MpRechargeConsumptionRecord;

/**
 * 充值、消费记录Mapper接口
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
public interface MpRechargeConsumptionRecordMapper 
{
    /**
     * 查询充值、消费记录
     * 
     * @param id 充值、消费记录主键
     * @return 充值、消费记录
     */
    public MpRechargeConsumptionRecord selectMpRechargeConsumptionRecordById(Long id);

    /**
     * 查询充值、消费记录列表
     * 
     * @param mpRechargeConsumptionRecord 充值、消费记录
     * @return 充值、消费记录集合
     */
    public List<MpRechargeConsumptionRecord> selectMpRechargeConsumptionRecordList(MpRechargeConsumptionRecord mpRechargeConsumptionRecord);

    public MpRechargeConsumptionRecord selectMpRechargeConsumptionRecordByUserId(MpRechargeConsumptionRecord mpRechargeConsumptionRecord);

    /**
     * 新增充值、消费记录
     * 
     * @param mpRechargeConsumptionRecord 充值、消费记录
     * @return 结果
     */
    public int insertMpRechargeConsumptionRecord(MpRechargeConsumptionRecord mpRechargeConsumptionRecord);

    /**
     * 修改充值、消费记录
     * 
     * @param mpRechargeConsumptionRecord 充值、消费记录
     * @return 结果
     */
    public int updateMpRechargeConsumptionRecord(MpRechargeConsumptionRecord mpRechargeConsumptionRecord);

    /**
     * 删除充值、消费记录
     * 
     * @param id 充值、消费记录主键
     * @return 结果
     */
    public int deleteMpRechargeConsumptionRecordById(Long id);

    /**
     * 批量删除充值、消费记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMpRechargeConsumptionRecordByIds(String[] ids);
}
