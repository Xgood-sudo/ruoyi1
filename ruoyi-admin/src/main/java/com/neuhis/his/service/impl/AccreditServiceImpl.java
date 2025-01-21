package com.neuhis.his.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.neuhis.his.domain.dto.Accredit;
import com.neuhis.his.mapper.AccreditMapper;
import com.neuhis.his.service.IAccreditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class AccreditServiceImpl implements IAccreditService {

    @Autowired
    AccreditMapper accreditMapper;
    @Override
    public List<Accredit> selectAccreditList(Accredit accredit) {
        return accreditMapper.selectAccreditList(accredit);
    }

    @Override
    public int insertAccredit(Accredit accredit) {
        return accreditMapper.insertAccredit(accredit);
    }

    @Override
    public int updateAccredit(Accredit accredit) {
        return accreditMapper.updateAccredit(accredit);
    }

    @Override
    public Accredit selectAccreditById(Long appid) {
        return accreditMapper.selectAccreditById(appid);
    }

    @Override
    public int deleteAccredit(String ids) {
        return accreditMapper.deleteAccredit(Convert.toStrArray(ids));
    }
}
