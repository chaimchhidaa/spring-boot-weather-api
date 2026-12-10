package com.meteoapi.apimeteo.services;

import com.meteoapi.apimeteo.dtos.GeocodingResponse;
import com.meteoapi.apimeteo.dtos.WeatherDto;

public interface WeatherService {




    WeatherDto getWeather(String city);

    GeocodingResponse getCoordinates(String city);














}
