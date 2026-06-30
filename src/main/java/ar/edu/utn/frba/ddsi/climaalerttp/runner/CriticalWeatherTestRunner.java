package ar.edu.utn.frba.ddsi.climaalerttp.runner;

import ar.edu.utn.frba.ddsi.climaalerttp.model.WeatherData;
import ar.edu.utn.frba.ddsi.climaalerttp.service.AlertService;
import ar.edu.utn.frba.ddsi.climaalerttp.storage.WeatherRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Profile("mail-test")
public class CriticalWeatherTestRunner implements CommandLineRunner {

  private final WeatherRepository weatherRepository;
  private final AlertService alertService;

  public CriticalWeatherTestRunner(
      WeatherRepository weatherRepository,
      AlertService alertService
  ) {
    this.weatherRepository = weatherRepository;
    this.alertService = alertService;
  }

  @Override
  public void run(String... args) {
    WeatherData criticalWeather = new WeatherData(
        "Buenos Aires",
        "Ciudad Autónoma de Buenos Aires",
        "Argentina",
        LocalDateTime.now(),
        40.0,       // Temperatura crítica
        80,         // Humedad crítica
        "Ola de calor",
        43.5,
        12.0,
        "N"
    );

    weatherRepository.save(criticalWeather);

    // Analiza y envía el correo sin esperar al cron.
    alertService.analyzeLatestWeather();
  }
}
