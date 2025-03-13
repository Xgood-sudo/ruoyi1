package com.neuhis.utils;

import com.ibm.icu.text.CharsetDetector;
import com.ibm.icu.text.CharsetMatch;

import java.io.UnsupportedEncodingException;

public class ZHS16GBKUtils {

    public static String decode(byte[] bytes) {
        CharsetDetector detector = new CharsetDetector();
        detector.setText(bytes);
        CharsetMatch match = detector.detect();

        if (match.getName().equals("GB2312") || match.getName().equals("GBK")|| match.getName().equals("GB18030")) {
            try {
                return new String(bytes, "GBK");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }

        return null;
    }
}