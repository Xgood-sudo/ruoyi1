package com.neuhis.utils;

public class IdcardUtil extends cn.hutool.core.util.IdcardUtil {

    /**
     *  根据身份证号判断用户性别返回男/女
     * @param cardNo
     * @return
     */
    public static String getSexCh(String cardNo) {
        String sexStr = "0";
        if (cardNo.length() == 15) {
            sexStr = cardNo.substring(14, 15);
        } else if (cardNo.length() == 18) {
            sexStr = cardNo.substring(16,17);
        }
        int sexNo = Integer.parseInt(sexStr);
        return sexNo % 2 == 0 ? "女" : "男";
    }

    /**
     *  根据身份证号判断用户性别返回M男/F女
     * @param cardNo
     * @return
     */
    public static String getSexMF(String cardNo) {
        String sexStr = "0";
        if (cardNo.length() == 15) {
            sexStr = cardNo.substring(14, 15);
        } else if (cardNo.length() == 18) {
            sexStr = cardNo.substring(16,17);
        }
        int sexNo = Integer.parseInt(sexStr);
        return sexNo % 2 == 0 ? "F" : "M";
    }
}
