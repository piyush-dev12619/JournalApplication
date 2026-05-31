package com.Learning.JournalApplication.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;
@Service
public class RedisService {


    @Autowired
     private StringRedisTemplate RedisTemplate;

    public String get(String key){

       return RedisTemplate.opsForValue().get(key);

    }


    public void set(String key, String value) {
        RedisTemplate.opsForValue().set(key, value, 10, TimeUnit.MINUTES);
    }
}
