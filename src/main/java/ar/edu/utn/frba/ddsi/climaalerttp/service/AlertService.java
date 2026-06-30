package ar.edu.utn.frba.ddsi.climaalerttp.service;


import ar.edu.utn.frba.ddsi.climaalerttp.model.WeatherData;
import ar.edu.utn.frba.ddsi.climaalerttp.storage.WeatherRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AlertService {

  private static final Logger LOGGER =
      LoggerFactory.getLogger(AlertService.class);

  private final WeatherRepository weatherRepository;
  private final EmailService notificationService;

  private LocalDateTime lastAlertedMeasurement;

  public AlertService(
      WeatherRepository weatherRepository,
      EmailService notificationService
  ) {
    this.weatherRepository = weatherRepository;
    this.notificationService = notificationService;
  }

  public void analyzeLatestWeather() {
    weatherRepository.findLatest().ifPresent(this::analyze);
  }

  private void analyze(WeatherData weather) {
    if (!weather.hasCriticalConditions()) {
      LOGGER.info("La última medición no presenta condiciones críticas");
      return;
    }

    if (weather.measuredAt().equals(lastAlertedMeasurement)) {
      LOGGER.info("La medición crítica ya fue notificada");
      return;
    }

    lastAlertedMeasurement = weather.measuredAt();

    LOGGER.warn(
        "Condiciones críticas detectadas: {} °C y {}% de humedad",
        weather.temperatureCelsius(),
        weather.humidity()
    );

    notificationService.sendWeatherAlert(weather);
  }
}
