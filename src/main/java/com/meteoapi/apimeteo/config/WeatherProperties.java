package com.meteoapi.apimeteo.config;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "weather")
@Data
public class WeatherProperties {

private String apiUrl;
private String geocodingUrl;






}
