package com.neuhis.his.service.impl;

import com.alibaba.fastjson.JSON;
import com.neuhis.his.domain.dto.Accredit;
import com.neuhis.his.domain.entity.LicenseEntity;
import com.neuhis.his.mapper.AccreditMapper;
import lombok.val;
import org.apache.commons.codec.binary.Base64;
import org.springframework.beans.factory.annotation.Autowired;


import javax.crypto.Cipher;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.*;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.*;


/**
 * 解密
 * Robin 2024-7-24
 */
public class LicenseServiceImpl {

    @Autowired
    static
    AccreditMapper accreditMapper;
    private static final String publicKey = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDOTHWHSe4E6XNER986YXj9o6q5zxosAus+RfP1O8OMakFcrKm8bGBp462XYu7Vt/Uu5+EyqsMakjmxDVqzbZ+6ikdr/IS44oYtvFwBBGMiqA4KOASv0GJHaU93oS1p0Ms2sIG5VeqHi14cr4eFyvmapxWdlzW1ht/NfXw8PjvBswIDAQAB";
    private static final String privateKey = "MIICdQIBADANBgkqhkiG9w0BAQEFAASCAl8wggJbAgEAAoGBAM5MdYdJ7gTpc0RH3zpheP2jqrnPGiwC6z5F8/U7w4xqQVysqbxsYGnjrZdi7tW39S7n4TKqwxqSObENWrNtn7qKR2v8hLjihi28XAEEYyKoDgo4BK/QYkdpT3ehLWnQyzawgblV6oeLXhyvh4XK+ZqnFZ2XNbWG3819fDw+O8GzAgMBAAECgYBoWaiBXFX3ShayDSDPKQrIUYdEIYv9gyR3BW9XNnm9hum09OmOk8tZBH+EOdjRZhGxPj1dIZ86y4g/FKAyblsCWWdzSjSe0IoZwGk+KfY4o7nCIbvKkjhU+tTW3EdVOXYg1djO6NWBNOWTtYg2yGnZF65GFms5clHG77Zrvy5YUQJBAPbIJw2h4Y0wfC3O7/aqSFMH3jK5bxg2Xa/06CqkKZM6rhlrcsYuWSjyPPInG1WXsTjq1UBtQD0hR4uSJmCSopcCQQDWAS/Sk4INhixLO/noY3/bJRv6MIvQCt3yLVcItKO/A4DiIwMJ9pQGSUXKmRygaD+CODS94iTmkBIQw06s6mlFAkAhKrVU97TArQuDfJRzql8eCairWJC9yFC/HUM2t+l+iBxt/irmx8Pj5OqcAPWDg2emJqmShxxjGt3qvDG8OPjxAkAr3g5pgec00n4d5etyYYMB7vdvL6hZOwEH9ZdTp4OxUgyHTln/HtZ0+2wc/YnKr9Pk45ScH9Ekmf+6A+8KrvppAkAhGfhtPsZr5VHvb6MTL/gFs5BFaEDDFINr4J3Jk1o0d4V7P4AQrxlBb2SBk06qveDupIesGXjhOR6zgh+Zx+6Y";

//    public static Map<String, String> genKeyPair() throws NoSuchAlgorithmException {
//        KeyPairGenerator keyPairGen = KeyPairGenerator.getInstance("RSA");
//
//        keyPairGen.initialize(1024, new SecureRandom());
//
//        KeyPair keyPair = keyPairGen.generateKeyPair();
//        RSAPrivateKey privateKey = (RSAPrivateKey) keyPair.getPrivate();   // 得到私钥
//        RSAPublicKey publicKey = (RSAPublicKey) keyPair.getPublic();  // 得到公钥
//        String publicKeyString = new String(Base64.encodeBase64(publicKey.getEncoded()));
//
//        String privateKeyString = new String(Base64.encodeBase64((privateKey.getEncoded())));
//
//        Map<String, String> map = new HashMap<>();
//        map.put("publicKey", publicKeyString);
//        map.put("privateKey", privateKeyString);
//
//        return map;
//    }

    public static String decrypt(String data) throws Exception {
        byte[] inputByte = Base64.decodeBase64(data.getBytes("UTF-8"));
        byte[] decoded = Base64.decodeBase64(publicKey);
        PublicKey pubKey =  KeyFactory.getInstance("RSA")
                .generatePublic(new X509EncodedKeySpec(decoded));
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, pubKey);
        String outStr = new String(cipher.doFinal(inputByte));
        return outStr;
    }
    public static String encrypt(String str) throws Exception {
        byte[] decoded = Base64.decodeBase64(privateKey);
        PrivateKey priKey = KeyFactory.getInstance("RSA").
                generatePrivate(new PKCS8EncodedKeySpec(decoded));
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, priKey);
        String outStr = Base64.encodeBase64String(cipher.doFinal(str.getBytes()));
        return outStr;
    }
    public static String getCpuId() throws Exception {
        String cpuId;
        String os = System.getProperty("os.name");
        os = os.toUpperCase();

        if ("LINUX".equals(os)) {
            cpuId = getLinuxCpuId("dmidecode -t processor | grep 'ID'", "ID", ":");
        } else {
            cpuId = getWindowsCpuId();
        }
        return cpuId.toUpperCase().replace(" ", "");
    }

    public static String getLinuxCpuId(String cmd, String record, String symbol) throws Exception {
        String execResult = executeLinuxCmd(cmd);
        String[] infos = execResult.split("\n");
        for (String info : infos) {
            info = info.trim();
            if (info.indexOf(record) != -1) {
                info.replace(" ", "");
                String[] sn = info.split(symbol);
                return sn[1];
            }
        }
        return null;
    }

    public static String executeLinuxCmd(String cmd) throws Exception {
        Runtime run = Runtime.getRuntime();
        Process process;
        process = run.exec(cmd);
        InputStream in = process.getInputStream();
        BufferedReader bs = new BufferedReader(new InputStreamReader(in));
        StringBuffer out = new StringBuffer();
        byte[] b = new byte[8192];
        for (int n; (n = in.read(b)) != -1; ) {
            out.append(new String(b, 0, n));
        }
        in.close();
        process.destroy();
        return out.toString();
    }

    public static String getWindowsCpuId() throws Exception {
        Process process = Runtime.getRuntime().exec(
                new String[]{"wmic", "cpu", "get", "ProcessorId"});
        process.getOutputStream().close();
        Scanner sc = new Scanner(process.getInputStream());
        sc.next();
        String serial = sc.next();
        return serial;
    }

    public static String checkLicense(String systemCode) {
        try {
            Accredit accredit = new Accredit();
            accredit.setPostPlatformCode(systemCode);
            List<Accredit> list = accreditMapper.selectAccreditList(accredit);
            String license0 = list.get(0).getLicenseCode();//mapper.getLicense(systemCode);
            String cpuId = getCpuId();
            String license = decrypt(license0);
            LicenseEntity licenseEntity = JSON.parseObject(license, LicenseEntity.class);
            if(licenseEntity.getCpuId().equals(cpuId) && licenseEntity.getExpireDate().after(new Date())&&licenseEntity.getPlatformCode().equals(license0))
            {
                return licenseEntity.getPlatformUrl();
            }else {
                return "";
            }

        }catch (Exception e)
        {
            return "";
        }
    }

}
