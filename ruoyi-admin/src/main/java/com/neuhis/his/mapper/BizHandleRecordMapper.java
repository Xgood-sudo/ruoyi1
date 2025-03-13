package com.neuhis.his.mapper;

import java.util.List;
import com.neuhis.his.domain.entity.BizHandleRecord;

/**
 * 任务调度记录Mapper接口
 * 
 * @author zhangbin
 * @date 2023-08-25
 */
public interface BizHandleRecordMapper 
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
     * 删除任务调度记录
     * 
     * @param handleId 任务调度记录主键
     * @return 结果
     */
    public int deleteBizHandleRecordByHandleId(Long handleId);

    /**
     * 批量删除任务调度记录
     * 
     * @param handleIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizHandleRecordByHandleIds(String[] handleIds);

    public List<BizHandleRecord> getAllRecordByType(BizHandleRecord bizHandleRecord);
}
