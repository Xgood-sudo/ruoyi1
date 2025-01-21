package com.neuhis.his.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neuhis.his.mapper.LogHl7PushRecordMapper;
import com.neuhis.his.domain.entity.LogHl7PushRecord;
import com.neuhis.his.service.ILogHl7PushRecordService;
import com.ruoyi.common.core.text.Convert;
import org.springframework.transaction.annotation.Transactional;

/**
 * 日志互联互通Service业务层处理
 * 
 * @author zhangbin
 * @date 2023-11-27
 */
@Service
@Transactional
public class LogHl7PushRecordServiceImpl implements ILogHl7PushRecordService 
{
    @Autowired
    private LogHl7PushRecordMapper logHl7PushRecordMapper;

    /**
     * 查询日志互联互通
     * 
     * @param id 日志互联互通主键
     * @return 日志互联互通
     */
    @Override
    public LogHl7PushRecord selectLogHl7PushRecordById(Long id)
    {
        return logHl7PushRecordMapper.selectLogHl7PushRecordById(id);
    }

    /**
     * 查询日志互联互通列表
     * 
     * @param logHl7PushRecord 日志互联互通
     * @return 日志互联互通
     */
    @Override
    public List<LogHl7PushRecord> selectLogHl7PushRecordList(LogHl7PushRecord logHl7PushRecord)
    {
        return logHl7PushRecordMapper.selectLogHl7PushRecordList(logHl7PushRecord);
    }

    /**
     * 新增日志互联互通
     * 
     * @param logHl7PushRecord 日志互联互通
     * @return 结果
     */
    @Override
    public int insertLogHl7PushRecord(LogHl7PushRecord logHl7PushRecord)
    {
        return logHl7PushRecordMapper.insertLogHl7PushRecord(logHl7PushRecord);
    }

    /**
     * 修改日志互联互通
     * 
     * @param logHl7PushRecord 日志互联互通
     * @return 结果
     */
    @Override
    public int updateLogHl7PushRecord(LogHl7PushRecord logHl7PushRecord)
    {
        return logHl7PushRecordMapper.updateLogHl7PushRecord(logHl7PushRecord);
    }

    /**
     * 批量删除日志互联互通
     * 
     * @param ids 需要删除的日志互联互通主键
     * @return 结果
     */
    @Override
    public int deleteLogHl7PushRecordByIds(String ids)
    {
        return logHl7PushRecordMapper.deleteLogHl7PushRecordByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除日志互联互通信息
     * 
     * @param id 日志互联互通主键
     * @return 结果
     */
    @Override
    public int deleteLogHl7PushRecordById(Long id)
    {
        return logHl7PushRecordMapper.deleteLogHl7PushRecordById(id);
    }

    @Override
    public int deleteLogHl7PushRecordHis()
    {
        return logHl7PushRecordMapper.deleteLogHl7PushRecordHis();
    }
}
