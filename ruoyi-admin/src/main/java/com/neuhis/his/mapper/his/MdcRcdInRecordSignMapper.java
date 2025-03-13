package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.MdcRcdInRecordSign;

import java.util.Date;
import java.util.List;

/**
 * 电子病历CA签名Mapper接口
 * 
 * @author ruoyi
 * @date 2025-03-13
 */
public interface MdcRcdInRecordSignMapper
{
    /**
     * 查询电子病历CA签名
     * 
     * @param id 电子病历CA签名主键
     * @return 电子病历CA签名
     */
    MdcRcdInRecordSign selectMdcRcdRecordSignById(Long id);

    /**
     * 查询电子病历CA签名列表
     * 
     * @param mdcRcdInRecordSign 电子病历CA签名
     * @return 电子病历CA签名集合
     */
    List<MdcRcdInRecordSign> selectMdcRcdRecordSignList(MdcRcdInRecordSign mdcRcdInRecordSign);

    /**
     * 查询没有签名时间的签名数据
     */
    List<MdcRcdInRecordSign> getEmrUnTimestampList(Date startTime, Date endTime, int limit);

    /**
     * 新增电子病历CA签名
     * 
     * @param mdcRcdInRecordSign 电子病历CA签名
     * @return 结果
     */
    int insertMdcRcdRecordSign(MdcRcdInRecordSign mdcRcdInRecordSign);

    /**
     * 修改电子病历CA签名
     * 
     * @param mdcRcdInRecordSign 电子病历CA签名
     * @return 结果
     */
    int updateMdcRcdRecordSign(MdcRcdInRecordSign mdcRcdInRecordSign);
}
