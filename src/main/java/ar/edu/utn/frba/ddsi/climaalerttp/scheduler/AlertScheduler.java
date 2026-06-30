package ar.edu.utn.frba.ddsi.climaalerttp.scheduler;

import ar.edu.utn.frba.ddsi.climaalerttp.service.AlertService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AlertScheduler {

  private final AlertService alertService;

  public AlertScheduler(AlertService alertService) {
    this.alertService = alertService;
  }

  @Scheduled(cron = "${weather.alert.cron}")
  public void analyzeWeather() {
    alertService.analyzeLatestWeather();
  }
}
