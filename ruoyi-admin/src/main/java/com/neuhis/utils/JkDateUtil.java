package com.neuhis.utils;

import cn.hutool.core.date.DateUtil;

import java.util.Date;
import java.util.Objects;

public class JkDateUtil {
    public static String nowYYYYMMDDHHMMSS() {
        return DateUtil.format(DateUtil.date(), "yyyyMMddHHmmss");
    }

    public static String format(Date date, String formatStr) {
        if (Objects.isNull(date)) {
            return "";
        }
        return DateUtil.format(date, formatStr);
    }

    public static String formatToYYYYMMDDHHMMSS(Date date) {
        if (Objects.isNull(date)) {
            return "";
        }
        return DateUtil.format(date, "yyyyMMddHHmmss");
    }
}
