package com.ace_brn.JJLCLogisticBackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching

public class  JjlcLogisticBackendApplication {
	public static void main(String[] args) {
		SpringApplication.run(JjlcLogisticBackendApplication.class, args);
	}

}
