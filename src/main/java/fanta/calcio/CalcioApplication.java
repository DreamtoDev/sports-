package fanta.calcio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class CalcioApplication {

	public static void main(String[] args) {
		SpringApplication.run(CalcioApplication.class, args);
	}

}
