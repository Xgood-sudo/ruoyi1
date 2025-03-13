package com.neuhis.his.service.impl;

import java.util.List;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neuhis.his.mapper.BizHandleRecordMapper;
import com.neuhis.his.domain.entity.BizHandleRecord;
import com.neuhis.his.service.IBizHandleRecordService;
import com.ruoyi.common.core.text.Convert;

/**
 * 任务调度记录Service业务层处理
 * 
 * @author zhangbin
 * @date 2023-08-25
 */
@Service
@DataSource(value = DataSourceType.MASTER)
public class BizHandleRecordServiceImpl implements IBizHandleRecordService 
{
    @Autowired
    private BizHandleRecordMapper bizHandleRecordMapper;

    /**
     * 查询任务调度记录
     * 
     * @param handleId 任务调度记录主键
     * @return 任务调度记录
     */
    @Override
    public BizHandleRecord selectBizHandleRecordByHandleId(Long handleId)
    {
        return bizHandleRecordMapper.selectBizHandleRecordByHandleId(handleId);
    }

    /**
     * 查询任务调度记录列表
     * 
     * @param bizHandleRecord 任务调度记录
     * @return 任务调度记录
     */
    @Override
    public List<BizHandleRecord> selectBizHandleRecordList(BizHandleRecord bizHandleRecord)
    {
        return bizHandleRecordMapper.selectBizHandleRecordList(bizHandleRecord);
    }

    /**
     * 新增任务调度记录
     * 
     * @param bizHandleRecord 任务调度记录
     * @return 结果
     */
    @Override
    public int insertBizHandleRecord(BizHandleRecord bizHandleRecord)
    {
        bizHandleRecord.setCreateTime(DateUtils.getNowDate());
        return bizHandleRecordMapper.insertBizHandleRecord(bizHandleRecord);
    }

    /**
     * 修改任务调度记录
     * 
     * @param bizHandleRecord 任务调度记录
     * @return 结果
     */
    @Override
    public int updateBizHandleRecord(BizHandleRecord bizHandleRecord)
    {
        bizHandleRecord.setUpdateTime(DateUtils.getNowDate());
        return bizHandleRecordMapper.updateBizHandleRecord(bizHandleRecord);
    }

    /**
     * 批量删除任务调度记录
     * 
     * @param handleIds 需要删除的任务调度记录主键
     * @return 结果
     */
    @Override
    public int deleteBizHandleRecordByHandleIds(String handleIds)
    {
        return bizHandleRecordMapper.deleteBizHandleRecordByHandleIds(Convert.toStrArray(handleIds));
    }

    /**
     * 删除任务调度记录信息
     * 
     * @param handleId 任务调度记录主键
     * @return 结果
     */
    @Override
    public int deleteBizHandleRecordByHandleId(Long handleId)
    {
        return bizHandleRecordMapper.deleteBizHandleRecordByHandleId(handleId);
    }

    @Override
    public List<BizHandleRecord> getAllRecordByType(BizHandleRecord bizHandleRecord){
        return bizHandleRecordMapper.getAllRecordByType(bizHandleRecord);
    }
}
