package ar.edu.utn.frba.ddsi.climaalerttp.client.dto;
import com.fasterxml.jackson.annotation.JsonProperty;

public record WeatherApiResponse(
    Location location,
    Current current
) {

  public record Location(
      String name,
      String region,
      String country
  ) {}

  public record Current(
      @JsonProperty("last_updated")
      String lastUpdated,

      @JsonProperty("temp_c")
      double temperatureCelsius,

      int humidity,

      Condition condition,

      @JsonProperty("feelslike_c")
      double feelsLikeCelsius,

      @JsonProperty("wind_kph")
      double windSpeedKph,

      @JsonProperty("wind_dir")
      String windDirection,

      @JsonProperty("pressure_mb")
      double pressureMb,

      @JsonProperty("precip_mm")
      double precipitationMm,

      int cloud,

      @JsonProperty("vis_km")
      double visibilityKm,

      double uv
  ) {}

  public record Condition(
      String text
  ) {}
}
