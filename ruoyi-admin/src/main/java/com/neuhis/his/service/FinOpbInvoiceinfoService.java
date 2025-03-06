package com.neuhis.his.service;

import com.neuhis.his.domain.entity.his.FinOpbInvoiceinfo;
public interface FinOpbInvoiceinfoService{

    int deleteByPrimaryKey(String invoiceNo,String transType,String invoiceSeq);

    int insert(FinOpbInvoiceinfo record);

    int insertSelective(FinOpbInvoiceinfo record);

    FinOpbInvoiceinfo selectByPrimaryKey(String invoiceNo,String transType,String invoiceSeq);

    int updateByPrimaryKeySelective(FinOpbInvoiceinfo record);

    int updateByPrimaryKey(FinOpbInvoiceinfo record);

}
