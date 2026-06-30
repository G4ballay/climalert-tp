package ar.edu.utn.frba.ddsi.climaalerttp.service;

import ar.edu.utn.frba.ddsi.climaalerttp.client.WeatherApiClient;
import ar.edu.utn.frba.ddsi.climaalerttp.client.dto.WeatherApiResponse;
import ar.edu.utn.frba.ddsi.climaalerttp.model.WeatherData;
import ar.edu.utn.frba.ddsi.climaalerttp.storage.WeatherRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class WeatherService {
  private static final DateTimeFormatter API_DATE_FORMAT =
      DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

  private final WeatherApiClient weatherApiClient;
  private final WeatherRepository weatherRepository;

  public WeatherService(
      WeatherApiClient weatherApiClient,
      WeatherRepository weatherRepository
  ) {
    this.weatherApiClient = weatherApiClient;
    this.weatherRepository = weatherRepository;
  }

  public WeatherData fetchAndSaveCurrentWeather() {
    WeatherApiResponse response = weatherApiClient.getCurrentWeather();

    var location = response.location();
    var current = response.current();

    WeatherData weatherData = new WeatherData(
        location.name(),
        location.region(),
        location.country(),
        LocalDateTime.parse(current.lastUpdated(), API_DATE_FORMAT),
        current.temperatureCelsius(),
        current.humidity(),
        current.condition().text(),
        current.feelsLikeCelsius(),
        current.windSpeedKph(),
        current.windDirection()
    );

    weatherRepository.save(weatherData);

    return weatherData;
  }
}
