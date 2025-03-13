package com.neuhis.his.service.impl.his;

import java.util.List;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neuhis.his.mapper.his.PdaPsrRatingRecordMapper;
import com.neuhis.his.domain.entity.HisPdaPsrRatingRecord;
import com.neuhis.his.service.his.IPdaPsrRatingRecordService;
import com.ruoyi.common.core.text.Convert;

/**
 * 压疮评分记录Service业务层处理
 * 
 * @author zhangbin
 * @date 2024-03-12
 */
@DataSource(value = DataSourceType.SLAVE)
@Service
@Slf4j
public class PdaPsrRatingRecordServiceImpl implements IPdaPsrRatingRecordService
{
    @Autowired
    private PdaPsrRatingRecordMapper hisPdaPsrRatingRecordMapper;

    /**
     * 查询压疮评分记录
     * 
     * @param ratingRecordId 压疮评分记录主键
     * @return 压疮评分记录
     */
    @Override
    public HisPdaPsrRatingRecord selectHisPdaPsrRatingRecordByRatingRecordId(String ratingRecordId)
    {
        return hisPdaPsrRatingRecordMapper.selectHisPdaPsrRatingRecordByRatingRecordId(ratingRecordId);
    }

    /**
     * 查询压疮评分记录列表
     * 
     * @param hisPdaPsrRatingRecord 压疮评分记录
     * @return 压疮评分记录
     */
    @Override
    public List<HisPdaPsrRatingRecord> selectHisPdaPsrRatingRecordList(HisPdaPsrRatingRecord hisPdaPsrRatingRecord)
    {
        return hisPdaPsrRatingRecordMapper.selectHisPdaPsrRatingRecordList(hisPdaPsrRatingRecord);
    }

    /**
     * 新增压疮评分记录
     * 
     * @param hisPdaPsrRatingRecord 压疮评分记录
     * @return 结果
     */
    @Override
    public int insertHisPdaPsrRatingRecord(HisPdaPsrRatingRecord hisPdaPsrRatingRecord)
    {
        return hisPdaPsrRatingRecordMapper.insertHisPdaPsrRatingRecord(hisPdaPsrRatingRecord);
    }

    /**
     * 修改压疮评分记录
     * 
     * @param hisPdaPsrRatingRecord 压疮评分记录
     * @return 结果
     */
    @Override
    public int updateHisPdaPsrRatingRecord(HisPdaPsrRatingRecord hisPdaPsrRatingRecord)
    {
        return hisPdaPsrRatingRecordMapper.updateHisPdaPsrRatingRecord(hisPdaPsrRatingRecord);
    }

    /**
     * 批量删除压疮评分记录
     * 
     * @param ratingRecordIds 需要删除的压疮评分记录主键
     * @return 结果
     */
    @Override
    public int deleteHisPdaPsrRatingRecordByRatingRecordIds(String ratingRecordIds)
    {
        return hisPdaPsrRatingRecordMapper.deleteHisPdaPsrRatingRecordByRatingRecordIds(Convert.toStrArray(ratingRecordIds));
    }

    /**
     * 删除压疮评分记录信息
     * 
     * @param ratingRecordId 压疮评分记录主键
     * @return 结果
     */
    @Override
    public int deleteHisPdaPsrRatingRecordByRatingRecordId(String ratingRecordId)
    {
        return hisPdaPsrRatingRecordMapper.deleteHisPdaPsrRatingRecordByRatingRecordId(ratingRecordId);
    }
}
