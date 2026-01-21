package com.weatherproject.weatherUtil;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.weatherproject.weatherEntity.WeatherEntity;
import com.weatherproject.weatherException.CityNotFoundException;

@Component
public class WeatherApiClient {

	@Value("${weather.api.key}")
	private String apiKey;

	private final RestTemplate restTemplate;

	// ✅ Constructor Injection ONLY
	public WeatherApiClient(RestTemplate restTemplate) {
		this.restTemplate = restTemplate;
	}

	public WeatherEntity fetchWeather(String city) {

		String url = "https://api.openweathermap.org/data/2.5/weather?q=" + city + "&appid=" + apiKey + "&units=metric";

		ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);

		if (response.getStatusCode() != HttpStatus.OK) {
			throw new CityNotFoundException("City not found");
		}

		Map body = response.getBody();

		WeatherEntity entity = new WeatherEntity();
		entity.setCity(city);
		entity.setCountry(((Map) body.get("sys")).get("country").toString());
		entity.setTemperature(Double.parseDouble(((Map) body.get("main")).get("temp").toString()));
		entity.setFeelsLike(Double.parseDouble(((Map) body.get("main")).get("feels_like").toString()));
		entity.setHumidity((Integer) ((Map) body.get("main")).get("humidity"));
		entity.setWindSpeed(Double.parseDouble(((Map) body.get("wind")).get("speed").toString()));
		entity.setDescription(((Map) ((List) body.get("weather")).get(0)).get("description").toString());
		entity.setFetchedAt(LocalDateTime.now());

		return entity;
	}
}
