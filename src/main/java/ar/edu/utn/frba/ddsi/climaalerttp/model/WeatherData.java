package ar.edu.utn.frba.ddsi.climaalerttp.model;


import java.time.LocalDateTime;

public record WeatherData(
    String location,
    String region,
    String country,
    LocalDateTime measuredAt,
    double temperatureCelsius,
    int humidity,
    String condition,
    double feelsLikeCelsius,
    double windSpeedKph,
    String windDirection
) {

  public boolean hasCriticalConditions() {
    return temperatureCelsius > 35 && humidity > 60;
  }
}
