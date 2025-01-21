package com.neuhis.his.service;

import java.util.List;
import com.neuhis.his.domain.entity.BizHandleRecord;

/**
 * 任务调度记录Service接口
 * 
 * @author zhangbin
 * @date 2023-08-25
 */
public interface IBizHandleRecordService 
{
    /**
     * 查询任务调度记录
     * 
     * @param handleId 任务调度记录主键
     * @return 任务调度记录
     */
    public BizHandleRecord selectBizHandleRecordByHandleId(Long handleId);

    /**
     * 查询任务调度记录列表
     * 
     * @param bizHandleRecord 任务调度记录
     * @return 任务调度记录集合
     */
    public List<BizHandleRecord> selectBizHandleRecordList(BizHandleRecord bizHandleRecord);

    /**
     * 新增任务调度记录
     * 
     * @param bizHandleRecord 任务调度记录
     * @return 结果
     */
    public int insertBizHandleRecord(BizHandleRecord bizHandleRecord);

    /**
     * 修改任务调度记录
     * 
     * @param bizHandleRecord 任务调度记录
     * @return 结果
     */
    public int updateBizHandleRecord(BizHandleRecord bizHandleRecord);

    /**
     * 批量删除任务调度记录
     * 
     * @param handleIds 需要删除的任务调度记录主键集合
     * @return 结果
     */
    public int deleteBizHandleRecordByHandleIds(String handleIds);

    /**
     * 删除任务调度记录信息
     * 
     * @param handleId 任务调度记录主键
     * @return 结果
     */
    public int deleteBizHandleRecordByHandleId(Long handleId);

    public List<BizHandleRecord> getAllRecordByType(BizHandleRecord bizHandleRecord);
}
