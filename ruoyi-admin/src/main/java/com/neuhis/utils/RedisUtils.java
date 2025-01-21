package com.neuhis.utils;

import com.ruoyi.common.utils.spring.SpringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.SerializationException;

import java.io.UnsupportedEncodingException;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;


/**
 * 描述信息
 *
 * @author dazer
 * @date 2025/1/21 17:54
 **/
public class RedisUtils {
    private static RedisTemplate<String, Object> redisTemplate = (RedisTemplate) SpringUtils.getBean("redisTemplate");

    private RedisUtils() {
    }

    public static RedisTemplate<String, Object> getInstance() {
        return redisTemplate;
    }

    public static Boolean isConnected() {
        return null == redisTemplate ? false : !redisTemplate.getConnectionFactory().getConnection().isClosed();
    }

    public static boolean expire(String key, long timeout) {
        return expire(key, timeout, TimeUnit.SECONDS);
    }

    public static boolean expire(String key, long timeout, TimeUnit unit) {
        Boolean ret = redisTemplate.expire(key, timeout, unit);
        return ret != null && ret;
    }

    public static boolean del(String key) {
        Boolean ret = redisTemplate.delete(key);
        return ret != null && ret;
    }

    public static long del(Collection<String> keys) {
        Long ret = redisTemplate.delete(keys);
        return ret == null ? 0L : ret;
    }

    public static void set(String key, Object value) {
        redisTemplate.opsForValue().set(key, value);
    }

    public static void set(String key, Object value, long timeout) {
        redisTemplate.opsForValue().set(key, value, timeout, TimeUnit.SECONDS);
    }

    public static Object get(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    public static <T> T get(String key, Class<T> clazz) {
        Object obj = redisTemplate.opsForValue().get(key);
        T ret = null;
        if (null != obj) {
            try {
                ret = clazz.cast(obj);
            } catch (ClassCastException var5) {
            }
        }

        return ret;
    }

    public static void hPut(String key, String hKey, Object value) {
        redisTemplate.opsForHash().put(key, hKey, value);
    }

    public static void hPutAll(String key, Map<String, Object> values) {
        redisTemplate.opsForHash().putAll(key, values);
    }

    public static Object hGet(String key, String hKey) {
        return redisTemplate.opsForHash().get(key, hKey);
    }

    public static List<Object> hMultiGet(String key, Collection<Object> hKeys) {
        return redisTemplate.opsForHash().multiGet(key, hKeys);
    }

    public static long sSet(String key, Object... values) {
        Long count = redisTemplate.opsForSet().add(key, values);
        return count == null ? 0L : count;
    }

    public static long sDel(String key, Object... values) {
        Long count = redisTemplate.opsForSet().remove(key, values);
        return count == null ? 0L : count;
    }

    public static long lPush(String key, Object value) {
        Long count = redisTemplate.opsForList().leftPush(key, value);
        return count == null ? 0L : count;
    }

    public static long lPushAll(String key, Collection<Object> values) {
        Long count = redisTemplate.opsForList().leftPushAll(key, values);
        return count == null ? 0L : count;
    }

    public static long lPushAll(String key, Object... values) {
        Long count = redisTemplate.opsForList().leftPushAll(key, values);
        return count == null ? 0L : count;
    }

    public static List<Object> getRange(String key, int start, int end) {
        return redisTemplate.opsForList().range(key, (long)start, (long)end);
    }

    public static Object rPop(String key) {
        return redisTemplate.hasKey(key) ? redisTemplate.opsForList().rightPop(key, 0L, TimeUnit.MINUTES) : null;
    }

    public static void publish(String key, Object obj) {
        redisTemplate.convertAndSend(key, obj);
    }

    public static Object deserialize(String str) throws SerializationException, UnsupportedEncodingException {
        return redisTemplate.getKeySerializer().deserialize(str.getBytes("utf-8"));
    }

    public static int incrementNumByRedisKey(String redisKey) {
        int num = Math.toIntExact(redisTemplate.opsForValue().increment(redisKey, 1L));
        return num;
    }
}
