package com.neuhis.his.service;

import com.neuhis.his.domain.entity.NsrStandardCode;
public interface INsrStandardCodeService {

    int deleteByPrimaryKey(String ncode);

    int insert(NsrStandardCode record);

    int insertSelective(NsrStandardCode record);

    NsrStandardCode selectByPrimaryKey(String ncode);

    int updateByPrimaryKeySelective(NsrStandardCode record);

    int updateByPrimaryKey(NsrStandardCode record);

}
