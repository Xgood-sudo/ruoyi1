package com.neuhis.his.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neuhis.his.mapper.LogPushRecordMapper;
import com.neuhis.his.domain.entity.LogPushRecord;
import com.neuhis.his.service.ILogPushRecordService;
import com.ruoyi.common.core.text.Convert;
import org.springframework.transaction.annotation.Transactional;

/**
 * 推送日志Service业务层处理
 * 
 * @author zhangbin
 * @date 2023-12-04
 */
@Service
@Transactional
public class LogPushRecordServiceImpl implements ILogPushRecordService 
{
    @Autowired
    private LogPushRecordMapper logPushRecordMapper;

    /**
     * 查询推送日志
     * 
     * @param id 推送日志主键
     * @return 推送日志
     */
    @Override
    public LogPushRecord selectLogPushRecordById(Long id)
    {
        return logPushRecordMapper.selectLogPushRecordById(id);
    }

    /**
     * 查询推送日志列表
     * 
     * @param logPushRecord 推送日志
     * @return 推送日志
     */
    @Override
    public List<LogPushRecord> selectLogPushRecordList(LogPushRecord logPushRecord)
    {
        return logPushRecordMapper.selectLogPushRecordList(logPushRecord);
    }

    /**
     * 新增推送日志
     * 
     * @param logPushRecord 推送日志
     * @return 结果
     */
    @Override
    public int insertLogPushRecord(LogPushRecord logPushRecord)
    {
        return logPushRecordMapper.insertLogPushRecord(logPushRecord);
    }

    /**
     * 修改推送日志
     * 
     * @param logPushRecord 推送日志
     * @return 结果
     */
    @Override
    public int updateLogPushRecord(LogPushRecord logPushRecord)
    {
        return logPushRecordMapper.updateLogPushRecord(logPushRecord);
    }

    /**
     * 批量删除推送日志
     * 
     * @param ids 需要删除的推送日志主键
     * @return 结果
     */
    @Override
    public int deleteLogPushRecordByIds(String ids)
    {
        return logPushRecordMapper.deleteLogPushRecordByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除推送日志信息
     * 
     * @param id 推送日志主键
     * @return 结果
     */
    @Override
    public int deleteLogPushRecordById(Long id)
    {
        return logPushRecordMapper.deleteLogPushRecordById(id);
    }

    @Override
    public int deleteLogPushRecordHis()
    {
        return logPushRecordMapper.deleteLogPushRecordHis();
    }
}
