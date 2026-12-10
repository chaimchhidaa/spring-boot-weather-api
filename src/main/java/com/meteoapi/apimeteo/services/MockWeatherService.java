package com.meteoapi.apimeteo.services;

import com.meteoapi.apimeteo.dtos.GeocodingResponse;
import com.meteoapi.apimeteo.dtos.WeatherDto;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("test")
public class MockWeatherService implements WeatherService {
    @Override
    public WeatherDto getWeather(String city) {
        return new WeatherDto(city, 25.0, 60.0);
    }

    @Override
    public GeocodingResponse getCoordinates(String city) {
        return new GeocodingResponse();
    }
}
