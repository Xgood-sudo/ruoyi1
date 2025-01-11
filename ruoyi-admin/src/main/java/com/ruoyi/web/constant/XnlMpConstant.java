package com.ruoyi.web.constant;

public class XnlMpConstant {

    public static final String USER_TYPE_MEMBER = "01";

    //待审批
    public static final Integer USER_APPOINTMENT_STATUS_PENDING_PROCESSING = 0;
    //审批通过
    public static final Integer USER_APPOINTMENT_STATUS_PASSED = 2;
    //已取消
    public static final Integer USER_APPOINTMENT_STATUS_PENDING_CANCEL = 3;
    //1 产品  2 专家  3 栏目
    public static final Long COLLECT_TYPE_PRODUCT = 1L;
    public static final Long COLLECT_TYPE_SPECIALIST = 2L;
    public static final Long COLLECT_TYPE_CONTENT = 3L;


    //充值
    public static final Integer RECORD_TYPE_RECHARGE = 1;
    //消费
    public static final Integer RECORD_TYPE_CONSUMPTION = 2;
}
