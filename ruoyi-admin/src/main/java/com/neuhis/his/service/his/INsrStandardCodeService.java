package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.NsrStandardCode;
public interface INsrStandardCodeService {

    int deleteByPrimaryKey(String ncode);

    int insert(NsrStandardCode record);

    int insertSelective(NsrStandardCode record);

    NsrStandardCode selectByPrimaryKey(String ncode);

    int updateByPrimaryKeySelective(NsrStandardCode record);

    int updateByPrimaryKey(NsrStandardCode record);

}
