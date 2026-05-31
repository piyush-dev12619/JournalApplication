package com.Learning.JournalApplication.Controller;


import com.Learning.JournalApplication.Entity.Weather;
import com.Learning.JournalApplication.service.WeatherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/weather")
@Tag(name = "Weather", description = "Weather information endpoints")
public class WeatherController {

    @Autowired
    private WeatherService weatherService;

    @GetMapping("/{city}")
    @Operation(summary = "Get Weather by City", description = "Retrieve current temperature for a specified city")
    @ApiResponse(responseCode = "200", description = "Temperature retrieved successfully")
    public ResponseEntity<?> checkWeather(
            @PathVariable
            @Parameter(description = "City name to fetch weather for")
            String city) {

        int temp = weatherService.getTemperature(city);
        return ResponseEntity.ok("Temp for "+ city + " is " + temp);
    }
}
