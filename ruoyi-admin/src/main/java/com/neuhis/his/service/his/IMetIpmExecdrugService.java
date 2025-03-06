package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.MetIpmExecdrug;
public interface IMetIpmExecdrugService {


    int deleteByPrimaryKey(String execSqn);

    int insert(MetIpmExecdrug record);

    int insertSelective(MetIpmExecdrug record);

    MetIpmExecdrug selectByPrimaryKey(String execSqn);

    int updateByPrimaryKeySelective(MetIpmExecdrug record);

    int updateByPrimaryKey(MetIpmExecdrug record);

}
