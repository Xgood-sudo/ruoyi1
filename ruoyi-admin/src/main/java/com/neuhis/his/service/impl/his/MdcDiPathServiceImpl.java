package com.neuhis.his.service.impl.his;

import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.his.domain.entity.his.FinIprInmaininfo;
import com.neuhis.his.domain.entity.his.FinOprRegister;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.neuhis.his.mapper.his.MdcDiPathMapper;
import com.neuhis.his.domain.entity.his.MdcDiPath;
import com.neuhis.his.service.his.IMdcDiPathService;

import java.util.List;

@Service
@DataSource(value = DataSourceType.SLAVE)
public class MdcDiPathServiceImpl implements IMdcDiPathService {

    @Autowired
    private MdcDiPathMapper mdcDiPathMapper;

    @Override
    public int insert(MdcDiPath record) {
        return mdcDiPathMapper.insert(record);
    }

    @Override
    public int insertSelective(MdcDiPath record) {
        return mdcDiPathMapper.insertSelective(record);
    }

    @Override
    public int deleteByPrimaryKey(Long id) {
        return mdcDiPathMapper.deleteByPrimaryKey(id);
    }

    @Override
    public MdcDiPath selectByPrimaryKey(Long id) {
        return mdcDiPathMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(MdcDiPath record) {
        return mdcDiPathMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(MdcDiPath record) {
        return mdcDiPathMapper.updateByPrimaryKey(record);
    }

    @Override
    public boolean checkAndSetDiagnosis(FinOprRegister finOprRegister) {
        if(finOprRegister==null) return false;
        if(StringUtils.isBlank(finOprRegister.getClinicCode())) return false;
        if(finOprRegister.getDiagnosisList()==null){
            MdcDiPath mdcDiPathParam = new MdcDiPath();
            mdcDiPathParam.setIsValid(Short.valueOf("1"));
            mdcDiPathParam.setIsChild(Short.valueOf("0"));
            mdcDiPathParam.setSerialNum(finOprRegister.getClinicCode());
            List<MdcDiPath> mdcDiPaths = mdcDiPathMapper.selectList(mdcDiPathParam);
            if (mdcDiPaths != null && mdcDiPaths.size() > 0) {
                finOprRegister.setDiagnosisList(mdcDiPaths);
            }
        }
        return true;
    }

    @Override
    public boolean checkAndSetDiagnosis(FinIprInmaininfo finIprInmaininfo) {
        if(finIprInmaininfo==null) return false;
        if(StringUtils.isBlank(finIprInmaininfo.getInpatientNo())) return false;
        if(finIprInmaininfo.getDiagnosisList()==null) {
            MdcDiPath mdcDiPathParam = new MdcDiPath();
            mdcDiPathParam.setIsValid(Short.valueOf("1"));
            mdcDiPathParam.setIsChild(Short.valueOf("0"));
            mdcDiPathParam.setSerialNum(finIprInmaininfo.getInpatientNo());
            List<MdcDiPath> mdcDiPaths = mdcDiPathMapper.selectList(mdcDiPathParam);
            if (mdcDiPaths != null && mdcDiPaths.size() > 0) {
                finIprInmaininfo.setDiagnosisList(mdcDiPaths);
            }
        }
        return true;
    }
}

