package com.neuhis.his.mapper.winlis;

import com.neuhis.his.domain.entity.winlis.LasRolPerson;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 人员管理
  Mapper接口
 * 
 * @author ruoyi
 * @date 2025-03-06
 */
public interface LasRolPersonMapper 
{
    /**
     * 查询人员管理
     * @param personid 人员管理
     * @return 人员管理
     */
    LasRolPerson selectLasRolPersonByPersonid(@Param(value ="personid") String personid);

    /**
     * 查询人员管理
     * @param lasRolPerson 人员管理
     * @return 人员管理
     */
    List<LasRolPerson> selectLasRolPersonList(LasRolPerson lasRolPerson);
}
