package com.weatherproject.weatherService;

import com.weatherproject.weatherModel.WeatherResponse;

public interface WeatherService {
    WeatherResponse getWeatherByCity(String city);
}
