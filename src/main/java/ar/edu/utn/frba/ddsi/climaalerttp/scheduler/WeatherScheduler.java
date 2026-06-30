package ar.edu.utn.frba.ddsi.climaalerttp.scheduler;

import ar.edu.utn.frba.ddsi.climaalerttp.model.WeatherData;
import ar.edu.utn.frba.ddsi.climaalerttp.service.WeatherService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class WeatherScheduler {

  private static final Logger LOGGER =
      LoggerFactory.getLogger(WeatherScheduler.class);

  private final WeatherService weatherService;

  public WeatherScheduler(WeatherService weatherService) {
    this.weatherService = weatherService;
  }

  @Scheduled(cron = "${weather.fetch.cron}")
  public void fetchCurrentWeather() {
    try {
      LOGGER.info("Consultando WeatherAPI...");

      WeatherData weatherData =
          weatherService.fetchAndSaveCurrentWeather();

      LOGGER.info("Medición guardada: {}", weatherData);
    } catch (Exception exception) {
      LOGGER.error(
          "No se pudo obtener la información climática",
          exception
      );
    }
  }
}
