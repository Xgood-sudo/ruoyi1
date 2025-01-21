package com.neuhis.his.service.impl;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.domain.entity.FinOpbInvoiceinfo;
import com.neuhis.his.mapper.FinOpbInvoiceinfoMapper;
import com.neuhis.his.service.FinOpbInvoiceinfoService;
import org.springframework.transaction.annotation.Transactional;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Slf4j
public class FinOpbInvoiceinfoServiceImpl implements FinOpbInvoiceinfoService{

    @Autowired
    private FinOpbInvoiceinfoMapper finOpbInvoiceinfoMapper;

    @Override
    public int deleteByPrimaryKey(String invoiceNo,String transType,String invoiceSeq) {
        return finOpbInvoiceinfoMapper.deleteByPrimaryKey(invoiceNo,transType,invoiceSeq);
    }

    @Override
    public int insert(FinOpbInvoiceinfo record) {
        return finOpbInvoiceinfoMapper.insert(record);
    }

    @Override
    public int insertSelective(FinOpbInvoiceinfo record) {
        return finOpbInvoiceinfoMapper.insertSelective(record);
    }

    @Override
    public FinOpbInvoiceinfo selectByPrimaryKey(String invoiceNo,String transType,String invoiceSeq) {
        return finOpbInvoiceinfoMapper.selectByPrimaryKey(invoiceNo,transType,invoiceSeq);
    }

    @Override
    public int updateByPrimaryKeySelective(FinOpbInvoiceinfo record) {
        return finOpbInvoiceinfoMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(FinOpbInvoiceinfo record) {
        return finOpbInvoiceinfoMapper.updateByPrimaryKey(record);
    }

}
