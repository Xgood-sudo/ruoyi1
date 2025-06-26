package com.ruoyi.framework.config;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator;
import com.ruoyi.common.utils.JacksonUtils;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/**
 * Redis使用Jackson序列化
 *
 * @author ruoyi
 */
public class JacksonJsonRedisSerializer<T> implements RedisSerializer<T> {
	public static final Charset DEFAULT_CHARSET = StandardCharsets.UTF_8;

	private final ObjectMapper objectMapper;
	private final Class<T> clazz;

	public JacksonJsonRedisSerializer(Class<T> clazz) {
		super();
		this.clazz = clazz;
		this.objectMapper = JacksonUtils.getObjectMapper();
		// 启用默认类型信息，用于反序列化
		this.objectMapper.activateDefaultTyping(
				LaissezFaireSubTypeValidator.instance,
				ObjectMapper.DefaultTyping.NON_FINAL,
				JsonTypeInfo.As.PROPERTY);
	}

	@Override
	public byte[] serialize(T t) throws SerializationException {
		if (t == null) {
			return new byte[0];
		}
		try {
			return objectMapper.writeValueAsString(t).getBytes(DEFAULT_CHARSET);
		} catch (JsonProcessingException e) {
			throw new SerializationException("Could not serialize object", e);
		}
	}

	@Override
	public T deserialize(byte[] bytes) throws SerializationException {
		if (bytes == null || bytes.length == 0) {
			return null;
		}
		String str = new String(bytes, DEFAULT_CHARSET);
		try {
			return objectMapper.readValue(str, clazz);
		} catch (JsonProcessingException e) {
			throw new SerializationException("Could not deserialize object", e);
		}
	}
}
