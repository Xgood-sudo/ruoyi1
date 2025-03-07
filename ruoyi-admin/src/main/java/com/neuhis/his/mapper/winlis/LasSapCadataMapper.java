package com.neuhis.his.mapper.winlis;

import com.neuhis.his.domain.entity.winlis.LasSapCadata;

import java.util.Date;
import java.util.List;

/**
 * CA签名信息
  对通过数字签名完成的数据进行保存Mapper接口
 * 
 * @author ruoyi
 * @date 2025-03-07
 */
public interface LasSapCadataMapper 
{
    /**
     * 查询CA签名信息
  对通过数字签名完成的数据进行保存
     * 
     * @param catime CA签名信息
  对通过数字签名完成的数据进行保存主键
     * @return CA签名信息
  对通过数字签名完成的数据进行保存
     */
    public LasSapCadata selectLasSapCadataByCatime(Date catime);

    /**
     * 查询CA签名信息
  对通过数字签名完成的数据进行保存列表
     * 
     * @param lasSapCadata CA签名信息
  对通过数字签名完成的数据进行保存
     * @return CA签名信息
  对通过数字签名完成的数据进行保存集合
     */
    public List<LasSapCadata> selectLasSapCadataList(LasSapCadata lasSapCadata);

    /**
     * 新增CA签名信息
  对通过数字签名完成的数据进行保存
     * 
     * @param lasSapCadata CA签名信息
  对通过数字签名完成的数据进行保存
     * @return 结果
     */
    public int insertLasSapCadata(LasSapCadata lasSapCadata);

    /**
     * 修改CA签名信息
  对通过数字签名完成的数据进行保存
     * 
     * @param lasSapCadata CA签名信息
  对通过数字签名完成的数据进行保存
     * @return 结果
     */
    public int updateLasSapCadata(LasSapCadata lasSapCadata);

    /**
     * 删除CA签名信息
  对通过数字签名完成的数据进行保存
     * 
     * @param catime CA签名信息
  对通过数字签名完成的数据进行保存主键
     * @return 结果
     */
    public int deleteLasSapCadataByCatime(Date catime);

    /**
     * 批量删除CA签名信息
  对通过数字签名完成的数据进行保存
     * 
     * @param catimes 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLasSapCadataByCatimes(String[] catimes);
}
