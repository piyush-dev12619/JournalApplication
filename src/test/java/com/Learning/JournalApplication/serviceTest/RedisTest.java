package com.Learning.JournalApplication.serviceTest;


import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;

@SpringBootTest
public class RedisTest {

@Autowired
    private StringRedisTemplate RedisTemplate;

@Disabled
@Test
    public void TestRedis(){

        //RedisTemplate.opsForValue().set("Email","piyush@gmail.com");

        Object salary=RedisTemplate.opsForValue().get("salary");
        int a=1;
    }

}
