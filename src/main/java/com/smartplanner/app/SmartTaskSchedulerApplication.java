package com.smartplanner.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.smartplanner")
@EntityScan("com.smartplanner.entity")
@EnableJpaRepositories("com.smartplanner.repository")
public class SmartTaskSchedulerApplication {
  public static void main(String[] args) { SpringApplication.run(SmartTaskSchedulerApplication.class, args); }
}
