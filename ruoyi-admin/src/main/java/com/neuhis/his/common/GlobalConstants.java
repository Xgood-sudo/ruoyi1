package com.neuhis.his.common;

import com.neuhis.his.domain.entity.FinIpbMedicinelist;

public class GlobalConstants {

    //推送状态缓存
    public static final String REDIS_PUSHSTATUS_PushRequestService = "neuhis:pushStatus:PushRequestService:isPushing";
    public static final String REDIS_PUSHSTATUS_PushRequestMysqlService = "neuhis:pushStatus:PushRequestMysqlService:isPushing";
    public static final String REDIS_PUSHSTATUS_ShfRequestService = "neuhis:pushStatus:ShfRequestService:isPushing";
    //支付信息推送状态
    public static final String REDIS_PUSHSTATUS_DftPayConfirmMzRequestService = "neuhis:pushStatus:DftPayConfirmMzRequestService:isPushing";
    public static final String REDIS_PUSHSTATUS_DftPayConfirmZyFeiYaoRequestService = "neuhis:pushStatus:DftPayConfirmZyFeiYaoRequestService:isPushing";
    public static final String REDIS_PUSHSTATUS_DftPayConfirmZyYaoRequestService = "neuhis:pushStatus:DftPayConfirmZyYaoRequestService:isPushing";
    //第三方支付信息推送状态
    public static final String REDIS_PUSHSTATUS_ThirdPayConfirmMzRequestService = "neuhis:pushStatus:ThirdPayConfirmMzRequestService:isPushing";
    public static final String REDIS_PUSHSTATUS_ThirdPayConfirmZyFeiYaoRequestService = "neuhis:pushStatus:ThirdPayConfirmZyFeiYaoRequestService:isPushing";
    public static final String REDIS_PUSHSTATUS_ThirdPayConfirmZyYaoRequestService = "neuhis:pushStatus:ThirdPayConfirmZyYaoRequestService:isPushing";
    //患者建档
    public static final String REDIS_PUSHSTATUS_AdtPatientRequestService = "neuhis:pushStatus:AdtPatientRequestService:isPushing";

    //支付确认时间缓存
    public static final String REDIS_PUSHCONTROLARG_CURRENTTIME_PAYCONFIRM_MENZHEN = "neuhis:pushControlArg:currentTime:payConfirm:menzhen:";
    public static final String REDIS_PUSHCONTROLARG_CURRENTTIME_PAYCONFIRM_ZHUYUAN_YAOPIN = "neuhis:pushControlArg:currentTime:payConfirm:zhuyuan:yaopin:";
    public static final String REDIS_PUSHCONTROLARG_CURRENTTIME_PAYCONFIRM_ZHUYUAN_FEIYAOPIN = "neuhis:pushControlArg:currentTime:payConfirm:zhuyuan:feiyaopin:";

    //第三方支付确认时间缓存
    public static final String REDIS_PUSHCONTROLARG_CURRENTTIME_THIRDPAYCONFIRM_MENZHEN = "neuhis:pushControlArg:currentTime:thirdPayConfirm:menzhen:";
    public static final String REDIS_PUSHCONTROLARG_CURRENTTIME_THIRDPAYCONFIRM_ZHUYUAN_YAOPIN = "neuhis:pushControlArg:currentTime:thirdPayConfirm:zhuyuan:yaopin:";
    public static final String REDIS_PUSHCONTROLARG_CURRENTTIME_THIRDPAYCONFIRM_ZHUYUAN_FEIYAOPIN = "neuhis:pushControlArg:currentTime:thirdPayConfirm:zhuyuan:feiyaopin:";

    //患者建档
    public static final String REDIS_PUSHCONTROLARG_CURRENTTIME_PATIENT_CREATE = "neuhis:pushControlArg:currentTime:patient:create:";

    /**
     * redis缓存数据
     */
    //部门基本信息缓存
    public static final String REDIS_DEPARTMENT = "neuhis:department:";
    //字典表缓存
    public static final String REDIS_DICTIONARY = "neuhis:dictionary:";

    //患者基本信息缓存（All）
    public static final String REDIS_PATIENTINFO = "neuhis:patientinfo:";
    //职工基本信息缓存（All）
    public static final String REDIS_EMPLOYEE = "neuhis:employee:";

    //挂号记录缓存
    public static final String REDIS_REGISTER = "neuhis:register:";
    //住院记录缓存
    public static final String REDIS_INMAININFO = "neuhis:inmaininfo:";

    //门诊医嘱缓存
    public static final String REDIS_METORDOORDER = "neuhis:metOrdoOrder:";
    //住院医嘱缓存
    public static final String REDIS_METORDIORDER = "neuhis:metOrdiOrder:";//住院医嘱缓存
    public static final String REDIS_METIPMORDER= "neuhis:metIpmOrder:";

    //药品信息
    public static final String REDIS_DRUGINFO = "neuhis:druginfo:";
    public static final String REDIS_DRUGINFO2 = "neuhis:druginfo2:";

    //非药品信息
    public static final String REDIS_UNDRUGINFO = "neuhis:undruginfo:";

    //住院药品缓存
    public static final String REDIS_FinIpbMedicinelist = "neuhis:FinIpbMedicinelist:";
    //住院非药品缓存
    public static final String REDIS_FinIpbItemlist = "neuhis:FinIpbItemlist:";

    //生命体征缓存
    public static final String REDIS_NsrNisRecordDetailList = "neuhis:NsrNisRecordDetailList:";

    //Oralce数据库SQL执行记录日志缓存
    public static final String REDIS_SQL_LOG = "neuhis:sqllog:";

    //生成电子发票错误数缓存
    public static final String REDIS_INVOICE_GENERATE_ERRORNUM = "neuhis:invoice:generate:errorNum:";
}
