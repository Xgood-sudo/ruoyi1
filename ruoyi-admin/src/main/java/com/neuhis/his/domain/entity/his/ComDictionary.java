package com.neuhis.his.domain.entity.his;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
    * 公共_常数表
    */
@Data
public class ComDictionary {
    /**
    * 常数类型
    */
    private String type;

    /**
    * 编码
    */
    private String code;

    /**
    * 名称
    */
    private String name;

    /**
    * 备注
    */
    private String mark;

    /**
    * 拼音码
    */
    private String spellCode;

    /**
    * 五笔码
    */
    private String wbCode;

    /**
    * 输入
    */
    private String inputCode;

    /**
    * 顺序号
    */
    private BigDecimal sortId;

    /**
    * 有效性标志 1 在用 0 停用
    */
    private String validState;

    /**
    * 操作员
    */
    private String operCode;

    /**
    * 操作时间
    */
    private Date operDate;

    /**
    * 父级医疗机构编码
    */
    private String parentCode;

    /**
    * 本机医疗机构编码
    */
    private String currentCode;

    /**
    * 分类名 或者 分值 或者其他额外信息 （xwx添加）
    */
    private String kindId;

    /**
    * (xwx添加） 只在院感模块 使用了
    */
    private String isCommon;

}