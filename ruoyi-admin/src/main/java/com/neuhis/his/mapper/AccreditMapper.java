package com.neuhis.his.mapper;

import com.neuhis.his.domain.dto.Accredit;

import java.util.List;


public interface AccreditMapper {
    List<Accredit> selectAccreditList(Accredit accredit);
    int insertAccredit(Accredit accredit);
    int updateAccredit(Accredit accredit);
    Accredit selectAccreditById(Long appid);
    int deleteAccredit(String[] ids);
}
