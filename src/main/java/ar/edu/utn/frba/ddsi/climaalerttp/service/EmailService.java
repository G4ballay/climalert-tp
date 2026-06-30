package ar.edu.utn.frba.ddsi.climaalerttp.service;

import ar.edu.utn.frba.ddsi.climaalerttp.model.WeatherData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class EmailService {
  private static final Logger LOGGER =
      LoggerFactory.getLogger(EmailService.class);

  private static final String[] RECIPIENTS = {
      "admin@clima.com",
      "emergencias@clima.com",
      "meteorologia@clima.com"
  };

  private final JavaMailSender mailSender;
  private final String sender;

  public EmailService(
      JavaMailSender mailSender,
      @Value("${spring.mail.username}") String sender
  ) {
    this.mailSender = mailSender;
    this.sender = sender;
  }

  @Async
  public CompletableFuture<Void> sendWeatherAlert(WeatherData weather) {
    SimpleMailMessage message = new SimpleMailMessage();

    message.setFrom(sender);
    message.setTo(RECIPIENTS);
    message.setSubject("Climalert: alerta meteorológica");
    message.setText(createMessage(weather));

    mailSender.send(message);

    return CompletableFuture.completedFuture(null);
  }

  private String createMessage(WeatherData weather) {
    return """
        Se detectaron condiciones climáticas críticas.

        Ubicación: %s, %s, %s
        Fecha de medición: %s
        Temperatura: %.1f °C
        Sensación térmica: %.1f °C
        Humedad: %d%%
        Condición: %s
        Velocidad del viento: %.1f km/h
        Dirección del viento: %s

        Criterio de alerta:
        - Temperatura mayor a 35 °C
        - Humedad superior al 60%%
        """.formatted(
        weather.location(),
        weather.region(),
        weather.country(),
        weather.measuredAt(),
        weather.temperatureCelsius(),
        weather.feelsLikeCelsius(),
        weather.humidity(),
        weather.condition(),
        weather.windSpeedKph(),
        weather.windDirection()
    );
  }
}
