package com.neuhis.his.service;

import com.ruoyi.common.core.domain.AjaxResult;
import com.neuhis.his.domain.entity.Hl7MessageRecord;

public interface IPushBaseRequestService {
    AjaxResult pushData(Hl7MessageRecord messageRecord);
}
