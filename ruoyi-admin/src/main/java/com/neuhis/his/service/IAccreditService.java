package com.neuhis.his.service;

import com.neuhis.his.domain.dto.Accredit;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IAccreditService {

    List<Accredit> selectAccreditList(Accredit accredit);
    int insertAccredit(Accredit accredit);
    int updateAccredit(Accredit accredit);
    Accredit selectAccreditById(Long appid);
    int deleteAccredit(String ids);
}
