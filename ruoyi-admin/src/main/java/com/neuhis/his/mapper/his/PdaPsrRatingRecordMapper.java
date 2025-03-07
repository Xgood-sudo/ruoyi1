package com.neuhis.his.mapper.his;

import java.util.List;
import com.neuhis.his.domain.entity.HisPdaPsrRatingRecord;

/**
 * 压疮评分记录Mapper接口
 * 
 * @author zhangbin
 * @date 2024-03-12
 */
public interface PdaPsrRatingRecordMapper
{
    /**
     * 查询压疮评分记录
     * 
     * @param ratingRecordId 压疮评分记录主键
     * @return 压疮评分记录
     */
    public HisPdaPsrRatingRecord selectHisPdaPsrRatingRecordByRatingRecordId(String ratingRecordId);

    /**
     * 查询压疮评分记录列表
     * 
     * @param hisPdaPsrRatingRecord 压疮评分记录
     * @return 压疮评分记录集合
     */
    public List<HisPdaPsrRatingRecord> selectHisPdaPsrRatingRecordList(HisPdaPsrRatingRecord hisPdaPsrRatingRecord);

    /**
     * 新增压疮评分记录
     * 
     * @param hisPdaPsrRatingRecord 压疮评分记录
     * @return 结果
     */
    public int insertHisPdaPsrRatingRecord(HisPdaPsrRatingRecord hisPdaPsrRatingRecord);

    /**
     * 修改压疮评分记录
     * 
     * @param hisPdaPsrRatingRecord 压疮评分记录
     * @return 结果
     */
    public int updateHisPdaPsrRatingRecord(HisPdaPsrRatingRecord hisPdaPsrRatingRecord);

    /**
     * 删除压疮评分记录
     * 
     * @param ratingRecordId 压疮评分记录主键
     * @return 结果
     */
    public int deleteHisPdaPsrRatingRecordByRatingRecordId(String ratingRecordId);

    /**
     * 批量删除压疮评分记录
     * 
     * @param ratingRecordIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHisPdaPsrRatingRecordByRatingRecordIds(String[] ratingRecordIds);
}
