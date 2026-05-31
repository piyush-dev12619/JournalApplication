package com.Learning.JournalApplication.service;

import com.Learning.JournalApplication.Entity.Weather;
import lombok.extern.slf4j.Slf4j;
import org.apache.el.stream.Stream;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

//@Component
@Slf4j
@Service
public class WeatherService {

    @Autowired
    private RestTemplate RestTemplate;

    @Autowired
    private RedisService redisService;

    @Value("${Weather.api.key}")
    private String APIKey;

    public int getTemperature(String city) {

        String key = "weather:" + city;

        //🔹 Step 1: Check Redis
        String cachedTemp = redisService.get(key);

        if (cachedTemp != null) {
            System.out.println("✅ Returning from Redis");
            return Integer.parseInt(cachedTemp);
}
            String url = "https://api.weatherstack.com/current?access_key="
                    + APIKey + "&query=" + city;

            Weather response = RestTemplate.getForObject(url, Weather.class);
            // ✅ SAFETY CHECK
            if (response == null || response.getCurrent() == null) {
                throw new RuntimeException("Invalid API response or city not found");
            }


            int temperature = response.getCurrent().temperature;
            // ✅ main line
        redisService.set(key,String.valueOf(temperature));
        return temperature;
        }

}
