package com.example.redis;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.RedisSerializer;

import com.example.redis.domain.ItemDto;

@Configuration
public class RedisConfig {
	@Bean
	// 이 뜻은 application.yml 설정 파일을 RedisConnectionFactory가 들고 있게되고
	// connectionfactory를 통해 redisTemplate를 초기화해주는것
	// 즉 RedisTemplate<String, ItemDto> template은 결과적으로 yml설정을 사용해서
	// redis에 접근하게 될것이라는뜻
	public RedisTemplate<String, ItemDto> rankTemplate(RedisConnectionFactory factory) {
		RedisTemplate<String, ItemDto> template = new RedisTemplate<>();
		template.setConnectionFactory(factory);
		template.setKeySerializer(RedisSerializer.string());
		template.setValueSerializer(RedisSerializer.json());
		return template;
	}
}
