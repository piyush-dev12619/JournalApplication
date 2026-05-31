package com.Learning.JournalApplication.Entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Data
public class Weather {

    private Current current;
    private Location location;
    private Request request;

@Data
    public static class AirQuality{
        public String co;
        public String no2;
        public String o3;
        public String so2;
        public String pm2_5;
        public String pm10;

    }

@Data
    public static class Current{
        @JsonProperty("observation_time")
        public String observation_time;
        public int temperature;
        @JsonProperty("weather_code")
        public int weather_code;
        public List<String> weather_icons;
        public List<String> weather_descriptions;
        public AirQuality air_quality;
        public int wind_speed;
        public int wind_degree;
        public String wind_dir;
        public int pressure;
        public int precip;
        public int humidity;
        public int cloudcover;
        public int feelslike;
        public int uv_index;
        public int visibility;
        public String is_day;
    }

    public static class Location{
        public String name;
        public String country;
        public String region;
        public String lat;
        private String lon;
        private String timezone_id;
        private String localtime;
        private int localtime_epoch;
        private String utc_offset;
    }

    private static class Request{
        private String type;
        private String query;
        private String language;
        private String unit;
    }

    private static class Root{
        private Request request;
        private Location location;
        private Current current;
    }


}
