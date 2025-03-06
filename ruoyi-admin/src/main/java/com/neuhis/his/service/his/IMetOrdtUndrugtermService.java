package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.MetOrdtUndrugterm;

import java.util.List;

public interface IMetOrdtUndrugtermService {

    int deleteByPrimaryKey(String termId);

    int insert(MetOrdtUndrugterm record);

    int insertSelective(MetOrdtUndrugterm record);

    MetOrdtUndrugterm selectByPrimaryKey(String termId);

    int updateByPrimaryKeySelective(MetOrdtUndrugterm record);

    int updateByPrimaryKey(MetOrdtUndrugterm record);

    List<MetOrdtUndrugterm> selectList(MetOrdtUndrugterm record);

    String selectSeq();
}
