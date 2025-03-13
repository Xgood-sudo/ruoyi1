package com.neuhis.his.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neuhis.his.mapper.LogShfPushRecordMapper;
import com.neuhis.his.domain.entity.LogShfPushRecord;
import com.neuhis.his.service.ILogShfPushRecordService;
import com.ruoyi.common.core.text.Convert;
import org.springframework.transaction.annotation.Transactional;

/**
 * 日志审方Service业务层处理
 * 
 * @author zhangbin
 * @date 2023-11-27
 */
@Service
@Transactional
public class LogShfPushRecordServiceImpl implements ILogShfPushRecordService 
{
    @Autowired
    private LogShfPushRecordMapper logShfPushRecordMapper;

    /**
     * 查询日志审方
     * 
     * @param id 日志审方主键
     * @return 日志审方
     */
    @Override
    public LogShfPushRecord selectLogShfPushRecordById(Long id)
    {
        return logShfPushRecordMapper.selectLogShfPushRecordById(id);
    }

    /**
     * 查询日志审方列表
     * 
     * @param logShfPushRecord 日志审方
     * @return 日志审方
     */
    @Override
    public List<LogShfPushRecord> selectLogShfPushRecordList(LogShfPushRecord logShfPushRecord)
    {
        return logShfPushRecordMapper.selectLogShfPushRecordList(logShfPushRecord);
    }

    /**
     * 新增日志审方
     * 
     * @param logShfPushRecord 日志审方
     * @return 结果
     */
    @Override
    public int insertLogShfPushRecord(LogShfPushRecord logShfPushRecord)
    {
        return logShfPushRecordMapper.insertLogShfPushRecord(logShfPushRecord);
    }

    /**
     * 修改日志审方
     * 
     * @param logShfPushRecord 日志审方
     * @return 结果
     */
    @Override
    public int updateLogShfPushRecord(LogShfPushRecord logShfPushRecord)
    {
        return logShfPushRecordMapper.updateLogShfPushRecord(logShfPushRecord);
    }

    /**
     * 批量删除日志审方
     * 
     * @param ids 需要删除的日志审方主键
     * @return 结果
     */
    @Override
    public int deleteLogShfPushRecordByIds(String ids)
    {
        return logShfPushRecordMapper.deleteLogShfPushRecordByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除日志审方信息
     * 
     * @param id 日志审方主键
     * @return 结果
     */
    @Override
    public int deleteLogShfPushRecordById(Long id)
    {
        return logShfPushRecordMapper.deleteLogShfPushRecordById(id);
    }

    @Override
    public int deleteLogShfPushRecordHis()
    {
        return logShfPushRecordMapper.deleteLogShfPushRecordHis();
    }
}
