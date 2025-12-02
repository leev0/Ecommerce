package com.example.productservice;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.redis.core.StringRedisTemplate;

@SpringBootApplication
@EnableCaching
public class ProductServiceApplication {

	@Autowired
	StringRedisTemplate redisTemplate;

	public static void main(String[] args) {
		SpringApplication.run(ProductServiceApplication.class, args);
	}

	@PostConstruct
	public void testConnection() {
		try {
			redisTemplate.opsForValue().set("spring-test", "connected");
			String value = redisTemplate.opsForValue().get("spring-test");
			System.out.println("Redis test value: " + value);
		} catch (Exception e) {
			System.err.println("connection failed: " + e.getMessage());
			e.printStackTrace();
		}
	}


}
