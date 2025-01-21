package com.neuhis.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.Verification;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.UnsupportedEncodingException;
import java.util.Date;

/**
 * 描述信息
 *
 * @author dazer
 * @date 2025/1/21 18:00
 **/
public class JWTUtil {
    public static final String USER_ID = "customUserId";
    public static final String DEPT_ID = "customDeptId";
    public static final String APPLICATION_ID = "applicationId";
    public static final String HEADER_TOKEN = "authorization";
    public static final String HEADER_DEVICE_ID = "deviceId";
    public static final String HEADER_IS_VIRTUAL = "isVirtual";
    private static final long EXPIRE_TIME = 604800000L;
    public static final long REFRESH_TIME = 300000L;
    private static final String SECRET = "neusoft2024";

    public JWTUtil() {
    }

    public static String createToken(Long userId) throws UnsupportedEncodingException {
        Date date = new Date(System.currentTimeMillis() + 604800000L);
        Algorithm algorithm = Algorithm.HMAC256("neusoft2024");
        return JWT.create().withClaim("customUserId", userId).withExpiresAt(date).sign(algorithm);
    }

    public static String createToken(Long userId, Long applicationId) throws UnsupportedEncodingException {
        Date date = new Date(System.currentTimeMillis() + 604800000L);
        Algorithm algorithm = Algorithm.HMAC256("neusoft2024");
        return JWT.create().withClaim("customUserId", userId).withClaim("applicationId", applicationId).withExpiresAt(date).sign(algorithm);
    }

    public static void verify(String token) throws UnsupportedEncodingException {
        DecodedJWT decodedJwt = getDecodedJwt(token);
        Algorithm algorithm = Algorithm.HMAC256("neusoft2024");
        Verification require = JWT.require(algorithm);
        Long userId = getUserId(decodedJwt);
        if (null != userId) {
            require.withClaim("customUserId", userId);
        }

        Long deptId = getDeptId(decodedJwt);
        if (null != deptId) {
            require.withClaim("customDeptId", deptId);
        }

        JWTVerifier verifier = require.build();
        verifier.verify(token);
    }

    public static Long getUserId(DecodedJWT jwt) {
        return jwt.getClaim("customUserId").asLong();
    }

    public static String getVirtual(DecodedJWT jwt) {
        return jwt.getClaim("isVirtual").asString();
    }

    public static Long getUserId(String token) {
        DecodedJWT decode = JWT.decode(token);
        return decode.getClaim("customUserId").asLong();
    }

    public static Long getDeptId(DecodedJWT jwt) {
        return jwt.getClaim("customDeptId").asLong();
    }

    public static DecodedJWT getDecodedJwt(String token) {
        return JWT.decode(token);
    }

    public static void setHeaderAndUserForApp(HttpServletRequest request, HttpServletResponse response, String HEADER_TOKEN, String USER_ID) {
        response.setHeader("authorization", HEADER_TOKEN);
        request.setAttribute("customUserId", USER_ID);
    }

    public static void setHeaderAndUserForDept(HttpServletRequest request, HttpServletResponse response, String HEADER_TOKEN, String DEPT_ID, String USER_ID) {
        response.setHeader("authorization", HEADER_TOKEN);
        request.setAttribute("customUserId", USER_ID);
        request.setAttribute("customDeptId", DEPT_ID);
    }

    public static void setHeaderForApp(HttpServletRequest request, HttpServletResponse response, String HEADER_TOKEN) {
        response.setHeader("authorization", HEADER_TOKEN);
    }
}
