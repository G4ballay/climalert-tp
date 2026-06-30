package ar.edu.utn.frba.ddsi.climaalerttp.storage;

import ar.edu.utn.frba.ddsi.climaalerttp.model.WeatherData;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class WeatherRepository {
  private final List<WeatherData> history = new CopyOnWriteArrayList<>();

  public void save(WeatherData weatherData) {
    history.add(weatherData);
  }

  public Optional<WeatherData> findLatest() {
    if(history.isEmpty()) {
      return Optional.empty();
    }
    return Optional.ofNullable(history.getLast());
  }
}
