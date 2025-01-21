package com.neuhis.his.app.controller;

import cn.hutool.core.util.IdcardUtil;
import cn.hutool.extra.pinyin.PinyinUtil;
import cn.hutool.json.JSONUtil;
import org.apache.commons.lang3.StringUtils;

public class TestMain {
    public static void main(String[] args) throws Exception {
        String a="abc";
        String s = StringUtils.leftPad(a, 12, "0");
        System.out.println(s);

    }
}
