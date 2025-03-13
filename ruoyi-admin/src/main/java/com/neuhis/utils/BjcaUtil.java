package com.neuhis.utils;

import cn.hutool.core.codec.Base64;
import com.alibaba.fastjson.JSON;
import com.google.gson.GsonBuilder;
import lombok.extern.slf4j.Slf4j;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.*;

/**
 * 北京CA签名、加密相关工具类
 * 北京CA测试，在线签名工具：https://demo-system.isignet.cn/signHelper/sign.html
 * @author dazer
 * @date 2025/3/3 19:07
 **/
@Slf4j
public class BjcaUtil {
    public static class  RequestUtils {

        /**
         * @param key: 密钥 secret 是由协同 签名系统生成的安全码 secureCode，通过协同签名管理页面的应用管理中获取，安全码 要与 appId 对应
         */
        public static String generateRequestJson(Map<String, String> request, String key) throws Exception {
            String jsonData = JSON.toJSONString(request);
            String data = generateSignString(request);
            System.out.println("hashData>>>>>："+data);

            String signature;
            signature = getHMAC(data.getBytes(), key.getBytes(), "HmacSHA256");//签名方式名称不能修改

            request.put("signature", signature);
            return new GsonBuilder().disableHtmlEscaping().create().toJson(request);
        }
        /**
         * 计算signature
         * @param request
         *  @param key: 密钥 secret 是由协同 签名系统生成的安全码 secureCode，通过协同签名管理页面的应用管理中获取，安全码 要与 appId 对应
         * @return signature
         * @throws Exception
         */
        public static String createSignature(String request, String key) throws Exception {
            String signature = getHMAC(request.getBytes(), key.getBytes(), "HmacSHA256");//签名方式名称不能修改
            System.out.println("signature>>>"+signature);
            return signature;
        }


        //常量字符�?
        private static final String AND = "&";
        private static final String EQUAL = "=";

        /**
         * 生成签名字符串，忽略掉转入的属
         *
         * @param props
         * @return
         */
        public static String generateSignString(Map<String, String> props) {

            StringBuilder sb = new StringBuilder();
            List<String> keys = new ArrayList<String>(props.keySet());
            Collections.sort(keys);

            for (int i = 0; i < keys.size(); i++) {
                String key = keys.get(i);
                Object value = props.get(key);
                if (value == null || "signature".equals(key)) {
                    continue;
                }

                if (i == props.size() - 1) {// 拼接时，不包括最后一�?&字符
                    sb.append(key).append(EQUAL).append(value);
                } else {
                    sb.append(key).append(EQUAL).append(value).append(AND);
                }
            }
            return sb.toString();
        }

        private static String getHMAC(byte[] data, byte[] key, String HmacAlgo) throws Exception {

            SecretKeySpec signingKey = new SecretKeySpec(key, HmacAlgo);
            Mac mac = Mac.getInstance(HmacAlgo);
            mac.init(signingKey);
            return Base64.encode(mac.doFinal(data));
            //return StringUtils.base64Encode(mac.doFinal(data));

        }
        public static String hashTojson(Map<String, String> certinfoMap) {

            String string = "{";
            for (Iterator it = certinfoMap.entrySet().iterator(); it.hasNext();) {
                Map.Entry e = (Map.Entry) it.next();
                string += "\"" + e.getKey() + "\":";
                string += "\"" + e.getValue() + "\",";
            }
            string = string.substring(0, string.lastIndexOf(","));
            string += "}";
            return string;
        }
    }

    public static class HTTPUtils {
        public static int TIME_OUT = 30000;
        public static String DEFAULT_CHARSET = "utf-8";

        public static String post(final String uRL, String data) throws Exception {
            long timeOut = 30000;
            URL url = new URL(uRL);

            StringBuffer sb = new StringBuffer("");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setReadTimeout( (int)timeOut);
            connection.setConnectTimeout( (int)timeOut);
            connection.setDoOutput(true);
            connection.setDoInput(true);
            connection.setRequestMethod("POST");
            connection.setUseCaches(false);
            connection.setRequestProperty("Accept-Charset", DEFAULT_CHARSET);
            connection.setRequestProperty("contentType", DEFAULT_CHARSET);

            connection.setInstanceFollowRedirects(true);
            connection.addRequestProperty("User-Agent", "MSSP-User-Agent");
            connection.setRequestProperty("Content-Type", "application/json");
            try{
                connection.connect();

                // post
                DataOutputStream out = new DataOutputStream(connection.getOutputStream());

                out.write(data.getBytes(DEFAULT_CHARSET));

                out.flush();
                out.close();

                InputStream is;
                if (connection.getResponseCode() != HttpURLConnection.HTTP_OK) {
                    connection.disconnect();
                    throw new Exception("HTTP ERROR :" + connection.getResponseCode());
                } else {
                    is = connection.getInputStream();
                }

                BufferedReader reader = new BufferedReader(new InputStreamReader(is, DEFAULT_CHARSET));
                String lines;
                sb = new StringBuffer("");
                while ((lines = reader.readLine()) != null) {
                    sb.append(lines);
                }
                reader.close();

                connection.disconnect();

            }catch(Exception e){
                e.printStackTrace();
            }
            return sb.toString();

        }

        public static String get(final String uRL, String data) throws Exception {
            long timeOut = 30000;
            URL url = new URL(uRL);

            StringBuffer sb = new StringBuffer("");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setReadTimeout( (int)timeOut);
            connection.setConnectTimeout( (int)timeOut);
            connection.setDoOutput(true);
            connection.setDoInput(true);
            connection.setRequestMethod("GET");
            connection.setUseCaches(false);
            connection.setRequestProperty("Accept-Charset", DEFAULT_CHARSET);
            connection.setRequestProperty("contentType", DEFAULT_CHARSET);

            connection.setInstanceFollowRedirects(true);
            connection.addRequestProperty("User-Agent", "MSSP-User-Agent");
            connection.setRequestProperty("Content-Type", "application/json");
            try{
                connection.connect();

                // post
                DataOutputStream out = new DataOutputStream(connection.getOutputStream());

                out.write(data.getBytes(DEFAULT_CHARSET));

                out.flush();
                out.close();

                InputStream is;
                if (connection.getResponseCode() != HttpURLConnection.HTTP_OK) {
                    connection.disconnect();
                    throw new Exception("HTTP ERROR :" + connection.getResponseCode());
                } else {
                    is = connection.getInputStream();
                }

                BufferedReader reader = new BufferedReader(new InputStreamReader(is, DEFAULT_CHARSET));
                String lines;
                sb = new StringBuffer("");
                while ((lines = reader.readLine()) != null) {
                    sb.append(lines);
                }
                reader.close();

                connection.disconnect();

            }catch(Exception e){
                e.printStackTrace();
            }
            return sb.toString();

        }
    }


}
