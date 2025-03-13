package com.neuhis.his.mapper.winlis;

import com.neuhis.his.domain.entity.winlis.LasSapCadata;
import com.neuhis.his.domain.vo.winlis.LasSapCadataWatingSignVo;

import java.util.Date;
import java.util.List;

/**
 * CA签名信息 对通过数字签名完成的数据进行保存Mapper接口
 * 
 * @author ruoyi
 * @date 2025-03-07
 */
public interface LasSapCadataMapper 
{
   /**
    * 查询等待CA签名的列表
    */
    List<LasSapCadataWatingSignVo> selectWaitingCaSignList(String testdateLike, Integer limit);
    /**
     * 新增CA签名信息 对通过数字签名完成的数据进行保存
     * 
     * @param lasSapCadata CA签名信息 对通过数字签名完成的数据进行保存
     * @return 结果
     */
    int insertLasSapCadata(LasSapCadata lasSapCadata);

    /**
     * 修改CA签名信息对通过数字签名完成的数据进行保存
     * @param lasSapCadata CA签名信息 对通过数字签名完成的数据进行保存
     * @return 结果
     */
    int updateLasSapCadata(LasSapCadata lasSapCadata);
}
