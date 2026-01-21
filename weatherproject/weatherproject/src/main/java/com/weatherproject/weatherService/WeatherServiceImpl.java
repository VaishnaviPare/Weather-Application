package com.weatherproject.weatherService;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.weatherproject.weatherDao.WeatherDao;
import com.weatherproject.weatherEntity.WeatherEntity;
import com.weatherproject.weatherModel.WeatherResponse;
import com.weatherproject.weatherUtil.WeatherApiClient;

@Service
public class WeatherServiceImpl implements WeatherService {
    
    private static final int CACHE_EXPIRY_MINUTES = 10;

    @Autowired
    private WeatherDao weatherDao;

    @Autowired
    private WeatherApiClient apiClient;

    @Override
    public WeatherResponse getWeatherByCity(String city) {

        Optional<WeatherEntity> cached = weatherDao.getWeatherByCity(city);

        if (cached.isPresent() &&
            cached.get().getFetchedAt().isAfter(LocalDateTime.now().minusMinutes(CACHE_EXPIRY_MINUTES))) {

            return mapToResponse(cached.get());
        }

        WeatherEntity freshData = apiClient.fetchWeather(city);
        weatherDao.save(freshData);

        return mapToResponse(freshData);
    }

    public WeatherDao getWeatherDao() {
		return weatherDao;
	}

	public void setWeatherDao(WeatherDao weatherDao) {
		this.weatherDao = weatherDao;
	}

	public WeatherApiClient getApiClient() {
		return apiClient;
	}

	public void setApiClient(WeatherApiClient apiClient) {
		this.apiClient = apiClient;
	}

	public static int getCacheExpiryMinutes() {
		return CACHE_EXPIRY_MINUTES;
	}

	private WeatherResponse mapToResponse(WeatherEntity entity) {
        WeatherResponse response = new WeatherResponse();
        response.setCity(entity.getCity());
        response.setCountry(entity.getCountry());
        response.setTemperature(entity.getTemperature());
        response.setFeelsLike(entity.getFeelsLike());
        response.setHumidity(entity.getHumidity());
        response.setWindSpeed(entity.getWindSpeed());
        response.setDescription(entity.getDescription());
        response.setLastUpdated(entity.getFetchedAt());
        return response;
    }
    
}

