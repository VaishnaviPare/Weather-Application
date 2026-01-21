package com.weatherproject.weatherDao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.weatherproject.weatherEntity.WeatherEntity;
import com.weatherproject.weatherRepository.WeatherRepository;

@Component
public class WeatherDao {

    @Autowired
    private WeatherRepository repository;

    public Optional<WeatherEntity> getWeatherByCity(String city) {
        return repository.findByCityIgnoreCase(city);
    }

    public WeatherEntity save(WeatherEntity entity) {
        return repository.save(entity);
    }

	public WeatherRepository getRepository() {
		return repository;
	}

	public void setRepository(WeatherRepository repository) {
		this.repository = repository;
	}
    
}
