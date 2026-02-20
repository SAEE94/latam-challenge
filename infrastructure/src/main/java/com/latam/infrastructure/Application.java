package com.latam.infrastructure;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@EntityScan(basePackages = "com.latam.dbadapter")
@SpringBootApplication(scanBasePackages = "com.latam")
@EnableJpaRepositories(basePackages = "com.latam.dbadapter")

public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

}
