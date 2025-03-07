package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.mapper.his.FinComExamorderMapper;
import com.neuhis.his.domain.entity.his.FinComExamorder;
import com.neuhis.his.service.his.IFinComExamorderService;

import java.util.List;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Slf4j
public class FinComExamorderServiceImpl implements IFinComExamorderService {

    @Autowired
    private FinComExamorderMapper finComExamorderMapper;

    @Override
    public int deleteByPrimaryKey(String id) {
        return finComExamorderMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insert(FinComExamorder record) {
        return finComExamorderMapper.insert(record);
    }

    @Override
    public int insertSelective(FinComExamorder record) {
        return finComExamorderMapper.insertSelective(record);
    }

    @Override
    public FinComExamorder selectByPrimaryKey(String id) {
        return finComExamorderMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(FinComExamorder record) {
        return finComExamorderMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(FinComExamorder record) {
        return finComExamorderMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<FinComExamorder> selectList(FinComExamorder record) {
        return finComExamorderMapper.selectList(record);
    }

    @Override
    public List<FinComExamorder> selectListByItemCode(String itemcode) {
        FinComExamorder record=new FinComExamorder();
        record.setItemcode(itemcode);
        record.setIsvaild("1");
        return finComExamorderMapper.selectList(record);
    }

    @Override
    public String selectSeq() {
        return finComExamorderMapper.selectSeq();
    }

}
