package com.neuhis.his.service.impl.his;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.util.StrUtil;
import com.neuhis.his.domain.entity.his.MdcRcdInRecordSign;
import com.neuhis.his.mapper.his.MdcRcdInRecordSignMapper;
import com.neuhis.his.service.IBjCaService;
import com.neuhis.his.service.his.IEmrCaService;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * EMR CA服务
 *
 * @author dazer
 * @date 2025/3/13 15:31
 **/
@Service
@DataSource(value = DataSourceType.SLAVE)
@Slf4j
public class EmrCaServiceImpl implements IEmrCaService {
    @Resource
    private MdcRcdInRecordSignMapper mdcRcdInRecordSignMapper;
    @Autowired
    private IBjCaService bjCaService;

    @Override
    public List<MdcRcdInRecordSign> getEmrUnTimestampList(Date startTime, Date endTime, int limit) {
        return mdcRcdInRecordSignMapper.getEmrUnTimestampList(startTime, endTime, limit);
    }

    @Override
    public String generateBjCaTimestamp(String oriDataBase64, String signature) {
        if (StrUtil.isEmpty(oriDataBase64) || StrUtil.isEmpty(signature) || !Base64.isBase64(oriDataBase64)) {
            return "";
        }
        return bjCaService.createAndGetTssInfo(oriDataBase64, signature);
    }

    @Override
    public String generateBjCaTimestamp(MdcRcdInRecordSign recordSign) {
        if (recordSign == null) {
            return "";
        }
        return generateBjCaTimestamp(recordSign.getOringinText(), recordSign.getCert());
    }
}
