package ar.edu.utn.frba.ddsi.climaalerttp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EnableAsync
public class ClimaAlertTpApplication {

  public static void main(String[] args) {
    SpringApplication.run(ClimaAlertTpApplication.class, args);
  }

}
