package com.neuhis.his.service.impl.his;

import cn.hutool.json.JSONUtil;
import com.neuhis.his.domain.entity.his.*;
import com.neuhis.his.mapper.his.*;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.utils.RedisUtils;
import com.neuhis.his.common.GlobalConstants;
import com.neuhis.his.domain.entity.*;
import com.neuhis.his.domain.entity.items.PVisit;
import com.neuhis.his.service.IBizHandleRecordService;
import com.neuhis.his.service.his.IFinOpbAccountService;
import com.neuhis.his.service.his.IMdcDiPathService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

import com.neuhis.his.service.his.IComPatientinfoService;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@DataSource(value = DataSourceType.SLAVE)
@Transactional
@Slf4j
public class ComPatientinfoServiceImpl implements IComPatientinfoService {

    @Resource
    private ComPatientinfoMapper comPatientinfoMapper;

    @Resource
    private FinOprRegisterMapper finOprRegisterMapper;

    @Resource
    private FinIprInmaininfoMapper finIprInmaininfoMapper;

    @Resource
    private MetMrsBaseMapper metMrsBaseMapper;

    @Autowired
    IFinOpbAccountService finOpbAccountService;

    @Resource
    private MetCasDiagnoseMapper metCasDiagnoseMapper;

    @Autowired
    private IBizHandleRecordService bizHandleRecordService;

    @Autowired
    IMdcDiPathService mdcDiPathService;

    @Override
    public Date getSysDateTime(){
        return comPatientinfoMapper.getSysDateTime();
    }

    @Override
    public int deleteByPrimaryKey(String cardNo) {
        return comPatientinfoMapper.deleteByPrimaryKey(cardNo);
    }

    @Override
    public int insert(ComPatientinfo record) {
        return comPatientinfoMapper.insert(record);
    }

    @Override
    public int insertSelective(ComPatientinfo record) {
        return comPatientinfoMapper.insertSelective(record);
    }

    @Override
    public ComPatientinfo selectByPrimaryKey(String cardNo) {
        return comPatientinfoMapper.selectByPrimaryKey(cardNo);
    }

    @Override
    public ComPatientinfo selectAllInfoByPrimaryKey(FinOprRegister finOprRegister) {
        return selectAllInfoByPrimaryKey(null,finOprRegister,null);
    }

    @Override
    public ComPatientinfo selectAllInfoByPrimaryKey(FinIprInmaininfo finIprInmaininfo) {
        return selectAllInfoByPrimaryKey(null,null,finIprInmaininfo);
    }

    @Override
    public ComPatientinfo selectAllInfoByPrimaryKey(String cardNo) {
        return selectAllInfoByPrimaryKey(cardNo,null,null);
    }

    @Override
    public ComPatientinfo selectAllInfoByPrimaryKey(String cardNo, FinOprRegister finOprRegister, FinIprInmaininfo finIprInmaininfo) {
        ComPatientinfo model = null;
        try {
            if (model == null) {
                if(finOprRegister!=null){
                    cardNo=finOprRegister.getCardNo();
                }
                if(finIprInmaininfo!=null){
                    cardNo=finIprInmaininfo.getCardNo();
                }
                model = comPatientinfoMapper.selectByPrimaryKey(cardNo);
                if (model != null) {
                    //账户信息赋值
                    FinOpbAccount finOpbAccount = finOpbAccountService.selectByCardNo(cardNo);
                    if(finOpbAccount!=null){
                        model.setFinOpbAccount(finOpbAccount);
                    }
                    //配置PVisit
                    PVisit pVisit = model.getPVisit();
                    if (finOprRegister != null) {
                        pVisit.setFinOprRegister(finOprRegister);
                    } else {
                        if (StringUtils.isNotBlank(model.getIdenno())) {
                            FinOprRegister finOprRegisterParam = new FinOprRegister();
                            finOprRegisterParam.setCardNo(model.getCardNo());
                            List<FinOprRegister> finOprRegisters = finOprRegisterMapper.selectList(finOprRegisterParam);
                            if (finOprRegisters.size() > 0) {
                                pVisit.setFinOprRegister(finOprRegisters.get(0));
                            }
                        }
                    }
                    if (finIprInmaininfo != null) {
                        pVisit.setFinIprInmaininfo(finIprInmaininfo);
                    } else {
                        if (StringUtils.isNotBlank(model.getCardNo())) {
                            FinIprInmaininfo finIprInmaininfoParam = new FinIprInmaininfo();
                            finIprInmaininfoParam.setCardNo(model.getCardNo());
                            List<FinIprInmaininfo> finIprInmaininfos = finIprInmaininfoMapper.selectList(finIprInmaininfoParam);
                            if (finIprInmaininfos.size() > 0) {
                                pVisit.setFinIprInmaininfo(finIprInmaininfos.get(0));
                            }
                        }
                    }
                    if (pVisit.getFinOprRegister() != null) {
                        //检查并设置诊断信息
                        mdcDiPathService.checkAndSetDiagnosis(pVisit.getFinOprRegister());
                    }
                    if (pVisit.getFinIprInmaininfo() != null) {
                        //检查并设置诊断信息
                        mdcDiPathService.checkAndSetDiagnosis(pVisit.getFinIprInmaininfo());
                        pVisit.init();
                    }
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        if(model!=null&&model.getFinOpbAccount()==null){
            model.setFinOpbAccount(new FinOpbAccount());
        }
        return model;
    }

    @Override
    public ComPatientinfo selectAllInfoByPrimaryKeyCache(FinOprRegister finOprRegister) {
        return selectAllInfoByPrimaryKeyCache(null,finOprRegister,null);
    }

    @Override
    public ComPatientinfo selectAllInfoByPrimaryKeyCache(FinIprInmaininfo finIprInmaininfo) {
        return selectAllInfoByPrimaryKeyCache(null,null,finIprInmaininfo);
    }

    @Override
    public ComPatientinfo selectAllInfoByPrimaryKeyCache(String cardNo) {
        return selectAllInfoByPrimaryKeyCache(cardNo,null,null);
    }

    @Override
    public ComPatientinfo selectAllInfoByPrimaryKeyCache(String cardNo,FinOprRegister finOprRegister,FinIprInmaininfo finIprInmaininfo) {
        if(finOprRegister!=null){
            cardNo=finOprRegister.getCardNo();
        }
        if(finIprInmaininfo!=null){
            cardNo=finIprInmaininfo.getCardNo();
        }
        ComPatientinfo model = RedisUtils.get(GlobalConstants.REDIS_PATIENTINFO + cardNo, ComPatientinfo.class);
        try {
            if (model == null) {
                model = selectAllInfoByPrimaryKey(cardNo, finOprRegister, finIprInmaininfo);
                if(model!=null){
                    RedisUtils.set(GlobalConstants.REDIS_PATIENTINFO + cardNo, model,60L * 60 * 24);
                }
            }
        }catch (Exception e){
            log.error(e.getMessage());
        }
        return model;
    }

    @Override
    public int updateByPrimaryKeySelective(ComPatientinfo record) {
        return comPatientinfoMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(ComPatientinfo record) {
        return comPatientinfoMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<ComPatientinfo> selectList(ComPatientinfo record){
        return comPatientinfoMapper.selectList(record);
    }

    @Override
    public List<ComPatientinfo> selectListLimit10(ComPatientinfo record){
        return comPatientinfoMapper.selectListLimit10(record);
    }

    @Override
    public List<ComPatientinfo> selectInHospitalList(ComPatientinfo record){
        return comPatientinfoMapper.selectInHospitalList(record);
    }

    @Override
    public boolean updateSex(ComPatientinfo record){
        //患者信息性别更新
        System.out.println(JSONUtil.toJsonStr(record));
//        comPatientinfoMapper.updateByPrimaryKeySelective(record);
        //住院记录性别更新
        FinIprInmaininfo finIprInmaininfoParam = new FinIprInmaininfo();
        finIprInmaininfoParam.setCardNo(record.getCardNo());
        List<FinIprInmaininfo> finIprInmaininfos = finIprInmaininfoMapper.selectList(finIprInmaininfoParam);

        finIprInmaininfos.forEach(mainInfoObj->{
            if(record.getSexCode()!=mainInfoObj.getSexCode()){
                FinIprInmaininfo finIprInmaininfo = new FinIprInmaininfo();
                finIprInmaininfo.setPatientNo(mainInfoObj.getPatientNo());
                finIprInmaininfo.setSexCode(record.getSexCode());
                System.out.println(JSONUtil.toJsonStr(finIprInmaininfo));
//                finIprInmaininfoMapper.updateByPrimaryKeySelective(finIprInmaininfo);
            }
            //病例首页性别更新
            MetMrsBase metMrsBaseParam = new MetMrsBase();
            metMrsBaseParam.setInpatientNo(mainInfoObj.getInpatientNo());
            List<MetMrsBase> metMrsBases = metMrsBaseMapper.selectList(metMrsBaseParam);
            metMrsBases.forEach(metObj->{
                if("M".equals(record.getSexCode())&&!"1".equals(metObj.getSexCode())){
                    MetMrsBase metMrsBase = new MetMrsBase();
                    metMrsBase.setInpatientNo(metObj.getInpatientNo());
                    metMrsBase.setSexCode("1");
                    System.out.println(JSONUtil.toJsonStr(metMrsBase));
//                    metMrsBaseMapper.updateByPrimaryKeySelective(metMrsBase);
                }
                if("F".equals(record.getSexCode())&&!"2".equals(metObj.getSexCode())){
                    MetMrsBase metMrsBase = new MetMrsBase();
                    metMrsBase.setInpatientNo(metObj.getInpatientNo());
                    metMrsBase.setSexCode("2");
                    System.out.println(JSONUtil.toJsonStr(metMrsBase));
//                    metMrsBaseMapper.updateByPrimaryKeySelective(metMrsBase);
                }
            });
        });
        return true;
    }

    @Override
    public List<ComPatientinfo> selectListNeedPush(ComPatientinfo record){
        return comPatientinfoMapper.selectListNeedPush(record);
    }

    @Override
    public List<HisSqlLogHis> selectUpdateLog(){
        return comPatientinfoMapper.selectUpdateLog();
    }
}
