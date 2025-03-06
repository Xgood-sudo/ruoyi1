package com.neuhis.his.domain.entity.his;

/**
 * 需填写检查申请单医嘱配置表
 */
public class FinComExamorder {
    /**
    * 主键
    */
    private String id;

    /**
    * 项目类型
    */
    private String itemtype;

    /**
    * 项目编码
    */
    private String itemcode;

    /**
    * 是否有效 "0"禁用 "1"有效
    */
    private String isvaild;

    /**
    * 关联注意事项
    */
    private String linkattention;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getItemtype() {
        return itemtype;
    }

    public void setItemtype(String itemtype) {
        this.itemtype = itemtype;
    }

    public String getItemcode() {
        return itemcode;
    }

    public void setItemcode(String itemcode) {
        this.itemcode = itemcode;
    }

    public String getIsvaild() {
        return isvaild;
    }

    public void setIsvaild(String isvaild) {
        this.isvaild = isvaild;
    }

    public String getLinkattention() {
        return linkattention;
    }

    public void setLinkattention(String linkattention) {
        this.linkattention = linkattention;
    }
}