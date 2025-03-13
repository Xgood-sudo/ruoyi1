package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.NsrNisRecordDetail;

import java.util.List;

public interface INsrNisRecordDetailService {

    int deleteByPrimaryKey(Long id);

    int insert(NsrNisRecordDetail record);

    int insertSelective(NsrNisRecordDetail record);

    NsrNisRecordDetail selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(NsrNisRecordDetail record);

    int updateByPrimaryKey(NsrNisRecordDetail record);

    List<NsrNisRecordDetail> selectList(NsrNisRecordDetail record);
    List<NsrNisRecordDetail> selectListCache(String inPatientNo);

}
