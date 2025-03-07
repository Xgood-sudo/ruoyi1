package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

import com.neuhis.his.domain.entity.his.FinOpbFeedetail;
import com.neuhis.his.mapper.his.FinOpbFeedetailMapper;
import com.neuhis.his.service.his.IFinOpbFeedetailService;

import java.util.List;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Slf4j
public class FinOpbFeedetailServiceImpl implements IFinOpbFeedetailService {

    @Resource
    private FinOpbFeedetailMapper finOpbFeedetailMapper;

    @Override
    public int deleteByPrimaryKey(String recipeNo,Short sequenceNo,String transType,String moOrder,String invoiceSeq) {
        return finOpbFeedetailMapper.deleteByPrimaryKey(recipeNo,sequenceNo,transType,moOrder,invoiceSeq);
    }

    @Override
    public int insert(FinOpbFeedetail record) {
        return finOpbFeedetailMapper.insert(record);
    }

    @Override
    public int insertSelective(FinOpbFeedetail record) {
        return finOpbFeedetailMapper.insertSelective(record);
    }

    @Override
    public FinOpbFeedetail selectByPrimaryKey(String recipeNo,Short sequenceNo,String transType,String moOrder,String invoiceSeq) {
        return finOpbFeedetailMapper.selectByPrimaryKey(recipeNo,sequenceNo,transType,moOrder,invoiceSeq);
    }

    @Override
    public int updateByPrimaryKeySelective(FinOpbFeedetail record) {
        return finOpbFeedetailMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(FinOpbFeedetail record) {
        return finOpbFeedetailMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<FinOpbFeedetail> selectList(FinOpbFeedetail record){
        return finOpbFeedetailMapper.selectList(record);
    }

    @Override
    public List<FinOpbFeedetail> selectListNeedPush(FinOpbFeedetail record){
        return finOpbFeedetailMapper.selectListNeedPush(record);
    }

    @Override
    public List<FinOpbFeedetail> selectNeedGenerVoinceList() {
        return finOpbFeedetailMapper.selectNeedGenerVoinceList();
    }
}
