package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.FinOpbAccount;

public interface FinOpbAccountMapper {
    int deleteByPrimaryKey(String accountNo);

    int insert(FinOpbAccount record);

    int insertSelective(FinOpbAccount record);

    FinOpbAccount selectByPrimaryKey(String accountNo);
    FinOpbAccount selectByCardNo(String cardNo);

    int updateByPrimaryKeySelective(FinOpbAccount record);

    int updateByPrimaryKey(FinOpbAccount record);
}