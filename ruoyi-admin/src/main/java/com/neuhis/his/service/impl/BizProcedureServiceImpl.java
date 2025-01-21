package com.neuhis.his.service.impl;

import java.io.File;
import java.io.FileReader;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.alibaba.druid.pool.DruidDataSource;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.neuhis.his.domain.dto.ProdureParam;
import com.neuhis.his.domain.dto.ProdureParamTypeEnum;
import com.neuhis.utils.HisCommonUtil;
import org.apache.ibatis.jdbc.ScriptRunner;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neuhis.his.mapper.BizProcedureMapper;
import com.neuhis.his.domain.entity.BizProcedure;
import com.neuhis.his.service.IBizProcedureService;
import com.ruoyi.common.core.text.Convert;

/**
 * 存储过程Service业务层处理
 * 
 * @author zhangbin
 * @date 2023-08-23
 */
@Service
@DataSource(value = DataSourceType.MASTER)
public class BizProcedureServiceImpl implements IBizProcedureService
{
    @Autowired
    private BizProcedureMapper bizProcedureMapper;

    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    @Autowired
    private DruidDataSource slaveDataSource;

    /**
     * 查询存储过程
     * 
     * @param id 存储过程主键
     * @return 存储过程
     */
    @Override
    public BizProcedure selectBizProcedureById(Long id)
    {
        return bizProcedureMapper.selectBizProcedureById(id);
    }

    /**
     * 查询存储过程列表
     * 
     * @param bizProcedure 存储过程
     * @return 存储过程
     */
    @Override
    public List<BizProcedure> selectBizProcedureList(BizProcedure bizProcedure)
    {
        return bizProcedureMapper.selectBizProcedureList(bizProcedure);
    }

    /**
     * 新增存储过程
     * 
     * @param bizProcedure 存储过程
     * @return 结果
     */
    @Override
    public int insertBizProcedure(BizProcedure bizProcedure)
    {
        bizProcedure.setCreateTime(DateUtils.getNowDate());
        return bizProcedureMapper.insertBizProcedure(bizProcedure);
    }

    /**
     * 修改存储过程
     * 
     * @param bizProcedure 存储过程
     * @return 结果
     */
    @Override
    public int updateBizProcedure(BizProcedure bizProcedure)
    {
        return bizProcedureMapper.updateBizProcedure(bizProcedure);
    }

    /**
     * 批量删除存储过程
     * 
     * @param ids 需要删除的存储过程主键
     * @return 结果
     */
    @Override
    public int deleteBizProcedureByIds(String ids)
    {
        return bizProcedureMapper.deleteBizProcedureByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除存储过程信息
     * 
     * @param id 存储过程主键
     * @return 结果
     */
    @Override
    public int deleteBizProcedureById(Long id)
    {
        return bizProcedureMapper.deleteBizProcedureById(id);
    }

    @Override
    public void runProcedure(BizProcedure bizProcedureParam) {
        //参数校验
        checkParam(bizProcedureParam);
        BizProcedure bizProcedure = bizProcedureMapper.selectBizProcedureById(bizProcedureParam.getId());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(bizProcedure.getProcedureUser()+"."+bizProcedure.getProcedureNameEn());
        stringBuilder.append("(");
        if(StringUtils.isNotBlank(bizProcedure.getParam1())){
            stringBuilder.append(getProcedureParamValue(bizProcedureParam.getParam1(),bizProcedure.getParamType1()));
        }
        if(StringUtils.isNotBlank(bizProcedure.getParam2())){
            stringBuilder.append(",");
            stringBuilder.append(getProcedureParamValue(bizProcedureParam.getParam2(),bizProcedure.getParamType2()));
        }
        if(StringUtils.isNotBlank(bizProcedure.getParam3())){
            stringBuilder.append(",");
            stringBuilder.append(getProcedureParamValue(bizProcedureParam.getParam3(),bizProcedure.getParamType3()));
        }
        if(StringUtils.isNotBlank(bizProcedure.getParam4())){
            stringBuilder.append(",");
            stringBuilder.append(getProcedureParamValue(bizProcedureParam.getParam4(),bizProcedure.getParamType4()));
        }
        if(StringUtils.isNotBlank(bizProcedure.getParam5())){
            stringBuilder.append(",");
            stringBuilder.append(getProcedureParamValue(bizProcedureParam.getParam5(),bizProcedure.getParamType5()));
        }
        stringBuilder.append(")");
        System.out.println(stringBuilder.toString());
        Connection conn=null;
        CallableStatement callableStatement=null;
        try {
            conn = slaveDataSource.getConnection();
            callableStatement = conn.prepareCall("{call "+stringBuilder.toString()+ "}");
            callableStatement.execute();
            // 关闭
        }catch(Exception e) {
            throw new ServiceException(e.getMessage());
        }finally {
            try {
                if(callableStatement!=null){
                    callableStatement.close();
                }
                if(conn!=null){
                    conn.close();
                }
            } catch (SQLException e) {
                throw new ServiceException(e.getMessage());
            }

        }
    }

    /**
     * 增加存储过程返回值，如果返回参数名称设置为msg，则执行完存储过程后弹出msg
     * @param bizProcedureParam
     * @return
     */
    @Override
    public String runProcedureV2(BizProcedure bizProcedureParam) {
        //参数校验
        AjaxResult checkResult = checkParam(bizProcedureParam);
        if(!checkResult.isSuccess()){
            return checkResult.get("msg").toString();
        }
        BizProcedure bizProcedure = bizProcedureMapper.selectBizProcedureById(bizProcedureParam.getId());
        StringBuilder stringBuilder = new StringBuilder();
        List<ProdureParam> paramList = new ArrayList<>();
        stringBuilder.append(bizProcedure.getProcedureUser()+"."+bizProcedure.getProcedureNameEn());
        stringBuilder.append("(");
        //设置入参
        if(StringUtils.isNotBlank(bizProcedure.getParam1())){
            stringBuilder.append("?");
            paramList.add(new ProdureParam(ProdureParamTypeEnum.IN,bizProcedure.getParamType1(),bizProcedureParam.getParam1()));
        }
        if(StringUtils.isNotBlank(bizProcedure.getParam2())){
            stringBuilder.append(",?");
            paramList.add(new ProdureParam(ProdureParamTypeEnum.IN,bizProcedure.getParamType2(),bizProcedureParam.getParam2()));
        }
        if(StringUtils.isNotBlank(bizProcedure.getParam3())){
            stringBuilder.append(",?");
            paramList.add(new ProdureParam(ProdureParamTypeEnum.IN,bizProcedure.getParamType3(),bizProcedureParam.getParam3()));
        }
        if(StringUtils.isNotBlank(bizProcedure.getParam4())){
            stringBuilder.append(",?");
            paramList.add(new ProdureParam(ProdureParamTypeEnum.IN,bizProcedure.getParamType4(),bizProcedureParam.getParam4()));
        }
        if(StringUtils.isNotBlank(bizProcedure.getParam5())){
            stringBuilder.append(",?");
            paramList.add(new ProdureParam(ProdureParamTypeEnum.IN,bizProcedure.getParamType5(),bizProcedureParam.getParam5()));
        }
        //设置出参
        if(StringUtils.isNotBlank(bizProcedure.getOutParam1())){
            stringBuilder.append(",?");
            paramList.add(new ProdureParam(ProdureParamTypeEnum.OUT,bizProcedure.getOutParamType1(),bizProcedureParam.getOutParam1()));
        }
        stringBuilder.append(")");
        System.out.println("执行存储过程："+stringBuilder.toString());
        Connection conn=null;
        CallableStatement callableStatement=null;
        try {
            conn = slaveDataSource.getConnection();
            String sql = "{call "+stringBuilder.toString()+ "}";
            CallableStatement cstmt = conn.prepareCall(sql);
            //设置参数
            int outParamIndex=0;
            for(int i=0;i<paramList.size();i++){
                ProdureParam produreParam = paramList.get(i);
                if(ProdureParamTypeEnum.IN.equals(produreParam.getParamTypeEnum())){
                    if("string".equals(produreParam.getParamType())){
                        cstmt.setString(i+1, produreParam.getParamValue());
                    }else if("number".equals(produreParam.getParamType())){
                        cstmt.setLong(i+1, Long.valueOf(produreParam.getParamValue()));
                    }
                }else if(ProdureParamTypeEnum.OUT.equals(produreParam.getParamTypeEnum())){
                    if("string".equals(produreParam.getParamType())){
                        cstmt.registerOutParameter(i+1, Types.VARCHAR);
                        outParamIndex=i+1;
                    }else if("number".equals(produreParam.getParamType())){
                        cstmt.registerOutParameter(i+1, Types.BIGINT);
                    }
                }
            }
            cstmt.execute();
            //获取出参
            if(StringUtils.isNotBlank(bizProcedure.getOutParam1())){
                if(outParamIndex>0){
                    String outParam1 = "成功，" + cstmt.getString(outParamIndex);
                    return outParam1;
                }
            }
            return "执行成功！";
        }catch(Exception e) {
            throw new ServiceException(e.getMessage());
        }finally {
            try {
                if(callableStatement!=null){
                    callableStatement.close();
                }
                if(conn!=null){
                    conn.close();
                }
            } catch (SQLException e) {
                throw new ServiceException(e.getMessage());
            }
        }
    }


    /**
     * 执行脚本
     * @param scriptFile
     * @return
     */
    @Override
    public boolean runScript(File scriptFile) {
        Connection conn = null;
        try {
            conn = slaveDataSource.getConnection();
            ScriptRunner runner = new ScriptRunner(conn);
            runner.setStopOnError(true);
            runner.setAutoCommit(true);
            //分隔符，还未验证具体功能
            runner.setFullLineDelimiter(false);
            //每条命令间的分隔符
            runner.setDelimiter("$$");
            runner.runScript(new FileReader(scriptFile));
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if(conn!=null){
                    conn.close();
                }
            } catch (Exception e) {
                throw new ServiceException(e.getMessage());
            }
        }
        return false;
    }

    private AjaxResult checkParam(BizProcedure bizProcedureParam){
        BizProcedure bizProcedure = bizProcedureMapper.selectBizProcedureById(bizProcedureParam.getId());
        //判断参数是否为空
        if(StringUtils.isNotBlank(bizProcedure.getParam1())&&StringUtils.isBlank(bizProcedureParam.getParam1())){
            return AjaxResult.warn(bizProcedure.getParam1() + "不能为空");
        }
        if(StringUtils.isNotBlank(bizProcedure.getParam2())&&StringUtils.isBlank(bizProcedureParam.getParam2())){
            return AjaxResult.warn(bizProcedure.getParam2() + "不能为空");
        }
        if(StringUtils.isNotBlank(bizProcedure.getParam3())&&StringUtils.isBlank(bizProcedureParam.getParam3())){
            return AjaxResult.warn(bizProcedure.getParam3() + "不能为空");
        }
        if(StringUtils.isNotBlank(bizProcedure.getParam4())&&StringUtils.isBlank(bizProcedureParam.getParam4())){
            return AjaxResult.warn(bizProcedure.getParam4() + "不能为空");
        }
        if(StringUtils.isNotBlank(bizProcedure.getParam5())&&StringUtils.isBlank(bizProcedureParam.getParam5())){
            return AjaxResult.warn(bizProcedure.getParam5() + "不能为空");
        }
        if(StringUtils.isNotBlank(bizProcedure.getParam1())){
            String newCardNumber = HisCommonUtil.cardNumberAutoCompletion(bizProcedure.getParam1(), bizProcedureParam.getParam1());
            if(StringUtils.isNotBlank(newCardNumber)){
                bizProcedureParam.setParam1(newCardNumber);
            }
        }
        //参数自动补零，参数合法性校验
        if(StringUtils.isNotBlank(bizProcedure.getParam2())){
            String newCardNumber = HisCommonUtil.cardNumberAutoCompletion(bizProcedure.getParam2(),bizProcedureParam.getParam2());
            if(StringUtils.isNotBlank(newCardNumber)){
                bizProcedureParam.setParam2(newCardNumber);
            }
        }
        if(StringUtils.isNotBlank(bizProcedure.getParam3())){
            String newCardNumber = HisCommonUtil.cardNumberAutoCompletion(bizProcedure.getParam3(),bizProcedureParam.getParam3());
            if(StringUtils.isNotBlank(newCardNumber)){
                bizProcedureParam.setParam3(newCardNumber);
            }
        }
        if(StringUtils.isNotBlank(bizProcedure.getParam4())){
            String newCardNumber = HisCommonUtil.cardNumberAutoCompletion(bizProcedure.getParam4(),bizProcedureParam.getParam4());
            if(StringUtils.isNotBlank(newCardNumber)){
                bizProcedureParam.setParam4(newCardNumber);
            }
        }
        if(StringUtils.isNotBlank(bizProcedure.getParam5())){
            String newCardNumber = HisCommonUtil.cardNumberAutoCompletion(bizProcedure.getParam5(),bizProcedureParam.getParam5());
            if(StringUtils.isNotBlank(newCardNumber)){
                bizProcedureParam.setParam5(newCardNumber);
            }
        }
        return AjaxResult.success();
    }

    private String getProcedureParamValue(String value,String type){
        if("number".equals(type)){
            return value + "";
        }else{
            return "'"+ value +"'";
        }
    }
}
