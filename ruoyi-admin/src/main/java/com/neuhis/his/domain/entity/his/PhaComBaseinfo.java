package com.neuhis.his.domain.entity.his;

import java.math.BigDecimal;
import java.util.Date;

/**
    * 药品目录表
    */
public class PhaComBaseinfo {
    /**
    * 药品编码
    */
    private String drugCode;

    /**
    * 商品名称
    */
    private String tradeName;

    /**
    * 商品名拼音码
    */
    private String spellCode;

    /**
    * 商品名五笔码
    */
    private String wbCode;

    /**
    * 商品名自定义码
    */
    private String customCode;

    /**
    * 通用名
    */
    private String regularName;

    /**
    * 通用名拼音码
    */
    private String regularSpell;

    /**
    * 通用名五笔码
    */
    private String regularWb;

    /**
    * 通用名自定义码
    */
    private String regularCustom;

    /**
    * 学名
    */
    private String formalName;

    /**
    * 学名拼音码
    */
    private String formalSpell;

    /**
    * 学名五笔码
    */
    private String formalWb;

    /**
    * 学名自定义码
    */
    private String formalCustom;

    /**
    * 别名
    */
    private String otherName;

    /**
    * 别名拼音码
    */
    private String otherSpell;

    /**
    * 别名五笔码
    */
    private String otherWb;

    /**
    * 别名自定义码
    */
    private String otherCustom;

    /**
    * 英文通用名
    */
    private String englishRegular;

    /**
    * 英文别名
    */
    private String englishOther;

    /**
    * 英文名
    */
    private String englishName;

    /**
    * 国际编码
    */
    private String internationalCode;

    /**
    * 国家编码
    */
    private String gbCode;

    /**
    * 系统类别
    */
    private String classCode;

    /**
    * 最小费用代码
    */
    private String feeCode;

    /**
    * 药品类别
    */
    private String drugType;

    /**
    * 药品性质
    */
    private String drugQuality;

    /**
    * 项目等级，1甲类，2乙类，3丙类 HIS4.5整合 存储药品等级(与医生职级对应)
    */
    private String itemGrade;

    /**
    * 规格
    */
    private String specs;

    /**
    * 参考零售价
    */
    private BigDecimal retailPrice;

    /**
    * 参考批发价
    */
    private BigDecimal wholesalePrice;

    /**
    * 最新购入价
    */
    private BigDecimal purchasePrice;

    /**
    * 最高零售价
    */
    private BigDecimal topRetailprice;

    /**
    * 包装单位
    */
    private String packUnit;

    /**
    * 包装数
    */
    private Short packQty;

    /**
    * 最小单位
    */
    private String minUnit;

    /**
    * 剂型编码
    */
    private String doseModelCode;

    /**
    * 基本剂量
    */
    private BigDecimal baseDose;

    /**
    * 剂量单位
    */
    private String doseUnit;

    /**
    * 用法编码
    */
    private String usageCode;

    /**
    * 频次编码
    */
    private String frequencyCode;

    /**
    * 一次用量
    */
    private BigDecimal onceDose;

    /**
    * 注意事项
    */
    private String caution;

    /**
    * 一级药理作用
    */
    private String phyFunction1;

    /**
    * 二级药理作用
    */
    private String phyFunction2;

    /**
    * 三级药理作用
    */
    private String phyFunction3;

    /**
    * 有效性标志 1 在用 0 停用 2 废弃
    */
    private String validState;

    /**
    * 自制标志 0-非自产，1-自产
    */
    private String selfFlag;

    /**
    * OCT标志 0非处方药 1处方药
    */
    private String octFlag;

    /**
    * GMP标志 0非GMP,1GMP
    */
    private String gmpFlag;

    /**
    * 是否需要试敏 0不需要1需要
    */
    private String testFlag;

    /**
    * 新药标记，用户维护1－新药，0－非新药
    */
    private String newFlag;

    /**
    * 附材标志 0-否，1-是
    */
    private String appendFlag;

    /**
    * 缺药标志 0-否，1-是
    */
    private String lackFlag;

    /**
    * 大屏幕显示标记0非屏幕显示 1为大屏幕显示
    */
    private String showFlag;

    /**
    * 招标标志 0非招标1招标
    */
    private String tenderFlag;

    /**
    * 招标价
    */
    private BigDecimal tenderPrice;

    /**
    * 中标公司
    */
    private String tenderCompany;

    /**
    * 中标开始日期
    */
    private Date tenderBegindate;

    /**
    * 中标结束日期
    */
    private Date tenderEnddate;

    /**
    * 最新供药公司(在入库时更新，用于生成药品采购单)
    */
    private String companyCode;

    /**
    * 价格形式
    */
    private String priceForm;

    /**
    * 招标采购合同编号
    */
    private String contractCode;

    /**
    * 产地
    */
    private String producingArea;

    /**
    * 生产厂家
    */
    private String producerCode;

    /**
    * 批文信息
    */
    private String approveInfo;

    /**
    * 商标
    */
    private String label;

    /**
    * 有效成分
    */
    private String ingredient;

    /**
    * 执行标准
    */
    private String executeStandard;

    /**
    * 储藏条件
    */
    private String storeCondition;

    /**
    * 药品简介
    */
    private String briefIntroduction;

    /**
    * 说明书内容
    */
    private String manual;

    /**
    * 条形码
    */
    private String barCode;

    /**
    * 旧系统药品编码
    */
    private String oldDrugCode;

    /**
    * 备注
    */
    private String mark;

    /**
    * 操作员
    */
    private String operCode;

    /**
    * 操作时间
    */
    private Date operDate;

    /**
    * 省限制 0不限制 1限制
    */
    private String specialFlag;

    /**
    * 市限制 0不限制 1限制
    */
    private String specialFlag1;

    /**
    * 自费项目 0假 1真
    */
    private String specialFlag2;

    /**
    * 特殊标记 0 无限制 1 等级限制  2 特限药品 对特限药品指定了医生/科室
    */
    private String specialFlag3;

    /**
    * 特殊标记
    */
    private String specialFlag4;

    /**
    * 变动类型(U更新, M特殊修改 ,N新药, S停用, A调价)
    */
    private String shiftType;

    private Date shiftDate;

    private String shiftMark;

    private String tradePicture;

    private String splitType;

    /**
    * 医保类型 - 西安
    */
    private String siType;

    /**
    * 医保药品类别 -西安
    */
    private String siDrugtype;

    /**
    * 医保限量 -西安
    */
    private BigDecimal siLimit;

    /**
    * 医保备注－西安
    */
    private String siMark;

    /**
    * 药品图片信息
    */
    private byte[] drugPicture;

    private byte[] drugPicture1;

    /**
    * 限量盒数(废弃)
    */
    private BigDecimal limateday;

    /**
    * 中成药包装数量
    */
    private BigDecimal pccpackqty;

    private String pccminUnit;

    /**
    * 医师提示
    */
    private String doctcaution;

    private String otherRegularName;

    /**
    * DDD值
    */
    private String ddd;

    private String aloneFlag;

    /**
    * 重点监控（一类、二类、三类、四类、五类、其他）(字典ZDJK)
    */
    private String zdjk;

    /**
    * 国谈品种
    */
    private String gtpz;

    /**
    * 集中采购
    */
    private String jzcg;

    /**
    * 药品YPID编码
    */
    private String ypid;

    /**
    * 品种通用名
    */
    private String pztym;

    /**
    * 药品通用名称（区别于上面的通用名）
    */
    private String yptym;

    /**
    * 生产企业
    */
    private String scqy;

    /**
    * 批准文号
    */
    private String pzwh;

    /**
    * 省平台ID
    */
    private String sptid;

    private String uploadFlag;

    /**
    * 高警示药品
    */
    private String gjsdrug;

    /**
    * 抗菌药物
    */
    private String kjyw;

    /**
    * 抗肿瘤药物
    */
    private String kzlyw;

    /**
    * 静脉药物 1 肠外营养 2 止吐药 3 肾上腺皮质激素 4 中药注射剂 5 质子泵抑制剂 6 抗菌药物 7 其它药物（预留其他药品分类接口）
    */
    private String jmyw;

    /**
    * 大体积静脉输液体积
    */
    private String dtjjmsy;

    /**
    * 抗肿瘤药物等级
    */
    private String antineoplasticLevel;

    /**
    * 长处方用药
    */
    private String ccfyy;

    /**
    * 罕见病用药
    */
    private String hjbyy;

    /**
    * 新重点监控（重点监控、监控1年）(字典ZDJK2)
    */
    private String zdjk2;

    public String getDrugCode() {
        return drugCode;
    }

    public void setDrugCode(String drugCode) {
        this.drugCode = drugCode;
    }

    public String getTradeName() {
        return tradeName;
    }

    public void setTradeName(String tradeName) {
        this.tradeName = tradeName;
    }

    public String getSpellCode() {
        return spellCode;
    }

    public void setSpellCode(String spellCode) {
        this.spellCode = spellCode;
    }

    public String getWbCode() {
        return wbCode;
    }

    public void setWbCode(String wbCode) {
        this.wbCode = wbCode;
    }

    public String getCustomCode() {
        return customCode;
    }

    public void setCustomCode(String customCode) {
        this.customCode = customCode;
    }

    public String getRegularName() {
        return regularName;
    }

    public void setRegularName(String regularName) {
        this.regularName = regularName;
    }

    public String getRegularSpell() {
        return regularSpell;
    }

    public void setRegularSpell(String regularSpell) {
        this.regularSpell = regularSpell;
    }

    public String getRegularWb() {
        return regularWb;
    }

    public void setRegularWb(String regularWb) {
        this.regularWb = regularWb;
    }

    public String getRegularCustom() {
        return regularCustom;
    }

    public void setRegularCustom(String regularCustom) {
        this.regularCustom = regularCustom;
    }

    public String getFormalName() {
        return formalName;
    }

    public void setFormalName(String formalName) {
        this.formalName = formalName;
    }

    public String getFormalSpell() {
        return formalSpell;
    }

    public void setFormalSpell(String formalSpell) {
        this.formalSpell = formalSpell;
    }

    public String getFormalWb() {
        return formalWb;
    }

    public void setFormalWb(String formalWb) {
        this.formalWb = formalWb;
    }

    public String getFormalCustom() {
        return formalCustom;
    }

    public void setFormalCustom(String formalCustom) {
        this.formalCustom = formalCustom;
    }

    public String getOtherName() {
        return otherName;
    }

    public void setOtherName(String otherName) {
        this.otherName = otherName;
    }

    public String getOtherSpell() {
        return otherSpell;
    }

    public void setOtherSpell(String otherSpell) {
        this.otherSpell = otherSpell;
    }

    public String getOtherWb() {
        return otherWb;
    }

    public void setOtherWb(String otherWb) {
        this.otherWb = otherWb;
    }

    public String getOtherCustom() {
        return otherCustom;
    }

    public void setOtherCustom(String otherCustom) {
        this.otherCustom = otherCustom;
    }

    public String getEnglishRegular() {
        return englishRegular;
    }

    public void setEnglishRegular(String englishRegular) {
        this.englishRegular = englishRegular;
    }

    public String getEnglishOther() {
        return englishOther;
    }

    public void setEnglishOther(String englishOther) {
        this.englishOther = englishOther;
    }

    public String getEnglishName() {
        return englishName;
    }

    public void setEnglishName(String englishName) {
        this.englishName = englishName;
    }

    public String getInternationalCode() {
        return internationalCode;
    }

    public void setInternationalCode(String internationalCode) {
        this.internationalCode = internationalCode;
    }

    public String getGbCode() {
        return gbCode;
    }

    public void setGbCode(String gbCode) {
        this.gbCode = gbCode;
    }

    public String getClassCode() {
        return classCode;
    }

    public void setClassCode(String classCode) {
        this.classCode = classCode;
    }

    public String getFeeCode() {
        return feeCode;
    }

    public void setFeeCode(String feeCode) {
        this.feeCode = feeCode;
    }

    public String getDrugType() {
        return drugType;
    }

    public void setDrugType(String drugType) {
        this.drugType = drugType;
    }

    public String getDrugQuality() {
        return drugQuality;
    }

    public void setDrugQuality(String drugQuality) {
        this.drugQuality = drugQuality;
    }

    public String getItemGrade() {
        return itemGrade;
    }

    public void setItemGrade(String itemGrade) {
        this.itemGrade = itemGrade;
    }

    public String getSpecs() {
        return specs;
    }

    public void setSpecs(String specs) {
        this.specs = specs;
    }

    public BigDecimal getRetailPrice() {
        return retailPrice;
    }

    public void setRetailPrice(BigDecimal retailPrice) {
        this.retailPrice = retailPrice;
    }

    public BigDecimal getWholesalePrice() {
        return wholesalePrice;
    }

    public void setWholesalePrice(BigDecimal wholesalePrice) {
        this.wholesalePrice = wholesalePrice;
    }

    public BigDecimal getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(BigDecimal purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public BigDecimal getTopRetailprice() {
        return topRetailprice;
    }

    public void setTopRetailprice(BigDecimal topRetailprice) {
        this.topRetailprice = topRetailprice;
    }

    public String getPackUnit() {
        return packUnit;
    }

    public void setPackUnit(String packUnit) {
        this.packUnit = packUnit;
    }

    public Short getPackQty() {
        return packQty;
    }

    public void setPackQty(Short packQty) {
        this.packQty = packQty;
    }

    public String getMinUnit() {
        return minUnit;
    }

    public void setMinUnit(String minUnit) {
        this.minUnit = minUnit;
    }

    public String getDoseModelCode() {
        return doseModelCode;
    }

    public void setDoseModelCode(String doseModelCode) {
        this.doseModelCode = doseModelCode;
    }

    public BigDecimal getBaseDose() {
        return baseDose;
    }

    public void setBaseDose(BigDecimal baseDose) {
        this.baseDose = baseDose;
    }

    public String getDoseUnit() {
        return doseUnit;
    }

    public void setDoseUnit(String doseUnit) {
        this.doseUnit = doseUnit;
    }

    public String getUsageCode() {
        return usageCode;
    }

    public void setUsageCode(String usageCode) {
        this.usageCode = usageCode;
    }

    public String getFrequencyCode() {
        return frequencyCode;
    }

    public void setFrequencyCode(String frequencyCode) {
        this.frequencyCode = frequencyCode;
    }

    public BigDecimal getOnceDose() {
        return onceDose;
    }

    public void setOnceDose(BigDecimal onceDose) {
        this.onceDose = onceDose;
    }

    public String getCaution() {
        return caution;
    }

    public void setCaution(String caution) {
        this.caution = caution;
    }

    public String getPhyFunction1() {
        return phyFunction1;
    }

    public void setPhyFunction1(String phyFunction1) {
        this.phyFunction1 = phyFunction1;
    }

    public String getPhyFunction2() {
        return phyFunction2;
    }

    public void setPhyFunction2(String phyFunction2) {
        this.phyFunction2 = phyFunction2;
    }

    public String getPhyFunction3() {
        return phyFunction3;
    }

    public void setPhyFunction3(String phyFunction3) {
        this.phyFunction3 = phyFunction3;
    }

    public String getValidState() {
        return validState;
    }

    public void setValidState(String validState) {
        this.validState = validState;
    }

    public String getSelfFlag() {
        return selfFlag;
    }

    public void setSelfFlag(String selfFlag) {
        this.selfFlag = selfFlag;
    }

    public String getOctFlag() {
        return octFlag;
    }

    public void setOctFlag(String octFlag) {
        this.octFlag = octFlag;
    }

    public String getGmpFlag() {
        return gmpFlag;
    }

    public void setGmpFlag(String gmpFlag) {
        this.gmpFlag = gmpFlag;
    }

    public String getTestFlag() {
        return testFlag;
    }

    public void setTestFlag(String testFlag) {
        this.testFlag = testFlag;
    }

    public String getNewFlag() {
        return newFlag;
    }

    public void setNewFlag(String newFlag) {
        this.newFlag = newFlag;
    }

    public String getAppendFlag() {
        return appendFlag;
    }

    public void setAppendFlag(String appendFlag) {
        this.appendFlag = appendFlag;
    }

    public String getLackFlag() {
        return lackFlag;
    }

    public void setLackFlag(String lackFlag) {
        this.lackFlag = lackFlag;
    }

    public String getShowFlag() {
        return showFlag;
    }

    public void setShowFlag(String showFlag) {
        this.showFlag = showFlag;
    }

    public String getTenderFlag() {
        return tenderFlag;
    }

    public void setTenderFlag(String tenderFlag) {
        this.tenderFlag = tenderFlag;
    }

    public BigDecimal getTenderPrice() {
        return tenderPrice;
    }

    public void setTenderPrice(BigDecimal tenderPrice) {
        this.tenderPrice = tenderPrice;
    }

    public String getTenderCompany() {
        return tenderCompany;
    }

    public void setTenderCompany(String tenderCompany) {
        this.tenderCompany = tenderCompany;
    }

    public Date getTenderBegindate() {
        return tenderBegindate;
    }

    public void setTenderBegindate(Date tenderBegindate) {
        this.tenderBegindate = tenderBegindate;
    }

    public Date getTenderEnddate() {
        return tenderEnddate;
    }

    public void setTenderEnddate(Date tenderEnddate) {
        this.tenderEnddate = tenderEnddate;
    }

    public String getCompanyCode() {
        return companyCode;
    }

    public void setCompanyCode(String companyCode) {
        this.companyCode = companyCode;
    }

    public String getPriceForm() {
        return priceForm;
    }

    public void setPriceForm(String priceForm) {
        this.priceForm = priceForm;
    }

    public String getContractCode() {
        return contractCode;
    }

    public void setContractCode(String contractCode) {
        this.contractCode = contractCode;
    }

    public String getProducingArea() {
        return producingArea;
    }

    public void setProducingArea(String producingArea) {
        this.producingArea = producingArea;
    }

    public String getProducerCode() {
        return producerCode;
    }

    public void setProducerCode(String producerCode) {
        this.producerCode = producerCode;
    }

    public String getApproveInfo() {
        return approveInfo;
    }

    public void setApproveInfo(String approveInfo) {
        this.approveInfo = approveInfo;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getIngredient() {
        return ingredient;
    }

    public void setIngredient(String ingredient) {
        this.ingredient = ingredient;
    }

    public String getExecuteStandard() {
        return executeStandard;
    }

    public void setExecuteStandard(String executeStandard) {
        this.executeStandard = executeStandard;
    }

    public String getStoreCondition() {
        return storeCondition;
    }

    public void setStoreCondition(String storeCondition) {
        this.storeCondition = storeCondition;
    }

    public String getBriefIntroduction() {
        return briefIntroduction;
    }

    public void setBriefIntroduction(String briefIntroduction) {
        this.briefIntroduction = briefIntroduction;
    }

    public String getManual() {
        return manual;
    }

    public void setManual(String manual) {
        this.manual = manual;
    }

    public String getBarCode() {
        return barCode;
    }

    public void setBarCode(String barCode) {
        this.barCode = barCode;
    }

    public String getOldDrugCode() {
        return oldDrugCode;
    }

    public void setOldDrugCode(String oldDrugCode) {
        this.oldDrugCode = oldDrugCode;
    }

    public String getMark() {
        return mark;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }

    public String getOperCode() {
        return operCode;
    }

    public void setOperCode(String operCode) {
        this.operCode = operCode;
    }

    public Date getOperDate() {
        return operDate;
    }

    public void setOperDate(Date operDate) {
        this.operDate = operDate;
    }

    public String getSpecialFlag() {
        return specialFlag;
    }

    public void setSpecialFlag(String specialFlag) {
        this.specialFlag = specialFlag;
    }

    public String getSpecialFlag1() {
        return specialFlag1;
    }

    public void setSpecialFlag1(String specialFlag1) {
        this.specialFlag1 = specialFlag1;
    }

    public String getSpecialFlag2() {
        return specialFlag2;
    }

    public void setSpecialFlag2(String specialFlag2) {
        this.specialFlag2 = specialFlag2;
    }

    public String getSpecialFlag3() {
        return specialFlag3;
    }

    public void setSpecialFlag3(String specialFlag3) {
        this.specialFlag3 = specialFlag3;
    }

    public String getSpecialFlag4() {
        return specialFlag4;
    }

    public void setSpecialFlag4(String specialFlag4) {
        this.specialFlag4 = specialFlag4;
    }

    public String getShiftType() {
        return shiftType;
    }

    public void setShiftType(String shiftType) {
        this.shiftType = shiftType;
    }

    public Date getShiftDate() {
        return shiftDate;
    }

    public void setShiftDate(Date shiftDate) {
        this.shiftDate = shiftDate;
    }

    public String getShiftMark() {
        return shiftMark;
    }

    public void setShiftMark(String shiftMark) {
        this.shiftMark = shiftMark;
    }

    public String getTradePicture() {
        return tradePicture;
    }

    public void setTradePicture(String tradePicture) {
        this.tradePicture = tradePicture;
    }

    public String getSplitType() {
        return splitType;
    }

    public void setSplitType(String splitType) {
        this.splitType = splitType;
    }

    public String getSiType() {
        return siType;
    }

    public void setSiType(String siType) {
        this.siType = siType;
    }

    public String getSiDrugtype() {
        return siDrugtype;
    }

    public void setSiDrugtype(String siDrugtype) {
        this.siDrugtype = siDrugtype;
    }

    public BigDecimal getSiLimit() {
        return siLimit;
    }

    public void setSiLimit(BigDecimal siLimit) {
        this.siLimit = siLimit;
    }

    public String getSiMark() {
        return siMark;
    }

    public void setSiMark(String siMark) {
        this.siMark = siMark;
    }

    public byte[] getDrugPicture() {
        return drugPicture;
    }

    public void setDrugPicture(byte[] drugPicture) {
        this.drugPicture = drugPicture;
    }

    public byte[] getDrugPicture1() {
        return drugPicture1;
    }

    public void setDrugPicture1(byte[] drugPicture1) {
        this.drugPicture1 = drugPicture1;
    }

    public BigDecimal getLimateday() {
        return limateday;
    }

    public void setLimateday(BigDecimal limateday) {
        this.limateday = limateday;
    }

    public BigDecimal getPccpackqty() {
        return pccpackqty;
    }

    public void setPccpackqty(BigDecimal pccpackqty) {
        this.pccpackqty = pccpackqty;
    }

    public String getPccminUnit() {
        return pccminUnit;
    }

    public void setPccminUnit(String pccminUnit) {
        this.pccminUnit = pccminUnit;
    }

    public String getDoctcaution() {
        return doctcaution;
    }

    public void setDoctcaution(String doctcaution) {
        this.doctcaution = doctcaution;
    }

    public String getOtherRegularName() {
        return otherRegularName;
    }

    public void setOtherRegularName(String otherRegularName) {
        this.otherRegularName = otherRegularName;
    }

    public String getDdd() {
        return ddd;
    }

    public void setDdd(String ddd) {
        this.ddd = ddd;
    }

    public String getAloneFlag() {
        return aloneFlag;
    }

    public void setAloneFlag(String aloneFlag) {
        this.aloneFlag = aloneFlag;
    }

    public String getZdjk() {
        return zdjk;
    }

    public void setZdjk(String zdjk) {
        this.zdjk = zdjk;
    }

    public String getGtpz() {
        return gtpz;
    }

    public void setGtpz(String gtpz) {
        this.gtpz = gtpz;
    }

    public String getJzcg() {
        return jzcg;
    }

    public void setJzcg(String jzcg) {
        this.jzcg = jzcg;
    }

    public String getYpid() {
        return ypid;
    }

    public void setYpid(String ypid) {
        this.ypid = ypid;
    }

    public String getPztym() {
        return pztym;
    }

    public void setPztym(String pztym) {
        this.pztym = pztym;
    }

    public String getYptym() {
        return yptym;
    }

    public void setYptym(String yptym) {
        this.yptym = yptym;
    }

    public String getScqy() {
        return scqy;
    }

    public void setScqy(String scqy) {
        this.scqy = scqy;
    }

    public String getPzwh() {
        return pzwh;
    }

    public void setPzwh(String pzwh) {
        this.pzwh = pzwh;
    }

    public String getSptid() {
        return sptid;
    }

    public void setSptid(String sptid) {
        this.sptid = sptid;
    }

    public String getUploadFlag() {
        return uploadFlag;
    }

    public void setUploadFlag(String uploadFlag) {
        this.uploadFlag = uploadFlag;
    }

    public String getGjsdrug() {
        return gjsdrug;
    }

    public void setGjsdrug(String gjsdrug) {
        this.gjsdrug = gjsdrug;
    }

    public String getKjyw() {
        return kjyw;
    }

    public void setKjyw(String kjyw) {
        this.kjyw = kjyw;
    }

    public String getKzlyw() {
        return kzlyw;
    }

    public void setKzlyw(String kzlyw) {
        this.kzlyw = kzlyw;
    }

    public String getJmyw() {
        return jmyw;
    }

    public void setJmyw(String jmyw) {
        this.jmyw = jmyw;
    }

    public String getDtjjmsy() {
        return dtjjmsy;
    }

    public void setDtjjmsy(String dtjjmsy) {
        this.dtjjmsy = dtjjmsy;
    }

    public String getAntineoplasticLevel() {
        return antineoplasticLevel;
    }

    public void setAntineoplasticLevel(String antineoplasticLevel) {
        this.antineoplasticLevel = antineoplasticLevel;
    }

    public String getCcfyy() {
        return ccfyy;
    }

    public void setCcfyy(String ccfyy) {
        this.ccfyy = ccfyy;
    }

    public String getHjbyy() {
        return hjbyy;
    }

    public void setHjbyy(String hjbyy) {
        this.hjbyy = hjbyy;
    }

    public String getZdjk2() {
        return zdjk2;
    }

    public void setZdjk2(String zdjk2) {
        this.zdjk2 = zdjk2;
    }
}