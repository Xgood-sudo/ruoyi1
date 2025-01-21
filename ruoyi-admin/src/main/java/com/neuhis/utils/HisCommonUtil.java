package com.neuhis.utils;

import com.ruoyi.common.utils.StringUtils;

public class HisCommonUtil {
    public static String cardNoAutoCompletion(String value){
        StringBuilder stringBuilder = new StringBuilder();
        if(StringUtils.isNotBlank(value)){
            if(value.length()<10){
                int zeroNum=10-value.length();
                for(int i=0;i<zeroNum;i++){
                    stringBuilder.append("0");
                }
                stringBuilder.append(value);
                return stringBuilder.toString();
            }
        }
        return value;
    }

    public static String patientNoAutoCompletion(String value){
        StringBuilder stringBuilder = new StringBuilder();
        if(StringUtils.isNotBlank(value)){
            if(value.length()<10){
                int zeroNum=10-value.length();
                for(int i=0;i<zeroNum;i++){
                    stringBuilder.append("0");
                }
                stringBuilder.append(value);
                return stringBuilder.toString();
            }
        }
        return value;
    }

    public static String invoiceNoAutoCompletion(String value){
        StringBuilder stringBuilder = new StringBuilder();
        if(StringUtils.isNotBlank(value)){
            if(value.length()<12){
                int zeroNum=12-value.length();
                for(int i=0;i<zeroNum;i++){
                    stringBuilder.append("0");
                }
                stringBuilder.append(value);
                return stringBuilder.toString();
            }
        }
        return value;
    }

    public static String cardNumberAutoCompletion(String paramName, String paramValue){
        String returnValue="";
        if(StringUtils.isNotBlank(paramName)){
            switch (paramName){
                case "门诊卡号":
                    returnValue = cardNoAutoCompletion(paramValue);
                    break;
                case "就诊卡号":
                    returnValue = cardNoAutoCompletion(paramValue);
                    break;
                case "住院号":
                    returnValue = patientNoAutoCompletion(paramValue);
                    break;
                case "发票号":
                    returnValue = invoiceNoAutoCompletion(paramValue);
                    break;
                default:
                    returnValue = paramValue;
                    break;
            }
        }
        return returnValue;
    }
}
