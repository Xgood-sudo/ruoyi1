package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.MetOpsArrange;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface MetOpsArrangeMapper {
    int deleteByPrimaryKey(@Param("operationno") String operationno, @Param("roleCode") String roleCode, @Param("emplCode") String emplCode);

    int insert(MetOpsArrange record);

    int insertSelective(MetOpsArrange record);

    MetOpsArrange selectByPrimaryKey(@Param("operationno") String operationno, @Param("roleCode") String roleCode, @Param("emplCode") String emplCode);

    int updateByPrimaryKeySelective(MetOpsArrange record);

    int updateByPrimaryKey(@Param("record") MetOpsArrange record);

    List<MetOpsArrange> selectList(MetOpsArrange record);
}