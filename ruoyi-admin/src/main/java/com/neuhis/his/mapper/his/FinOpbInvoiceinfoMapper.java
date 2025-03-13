package com.neuhis.his.mapper.his;

import com.neuhis.his.domain.entity.his.FinOpbInvoiceinfo;
import org.apache.ibatis.annotations.Param;

public interface FinOpbInvoiceinfoMapper {
    int deleteByPrimaryKey(@Param("invoiceNo") String invoiceNo, @Param("transType") String transType, @Param("invoiceSeq") String invoiceSeq);

    int insert(FinOpbInvoiceinfo record);

    int insertSelective(FinOpbInvoiceinfo record);

    FinOpbInvoiceinfo selectByPrimaryKey(@Param("invoiceNo") String invoiceNo, @Param("transType") String transType, @Param("invoiceSeq") String invoiceSeq);

    int updateByPrimaryKeySelective(FinOpbInvoiceinfo record);

    int updateByPrimaryKey(FinOpbInvoiceinfo record);
}