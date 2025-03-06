package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.MetOpsArrange;

import java.util.List;

public interface IMetOpsArrangeService {

    int insert(MetOpsArrange record);

    int insertSelective(MetOpsArrange record);

    int deleteByPrimaryKey(String operationno, String roleCode, String emplCode);

    MetOpsArrange selectByPrimaryKey(String operationno, String roleCode, String emplCode);

    int updateByPrimaryKeySelective(MetOpsArrange record);

    int updateByPrimaryKey(MetOpsArrange record);

    List<MetOpsArrange> selectList(MetOpsArrange record);
}

