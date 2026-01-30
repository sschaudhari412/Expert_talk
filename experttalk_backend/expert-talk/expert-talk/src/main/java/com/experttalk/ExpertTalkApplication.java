package com.experttalk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ExpertTalkApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExpertTalkApplication.class, args);
	}

}
