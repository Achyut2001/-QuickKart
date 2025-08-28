package com.tdit;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.tdit.feignclient")
@SpringBootApplication
public class LocationAvailabilityServiceApplication {
   	public static void main(String[] args) {
		SpringApplication.run(LocationAvailabilityServiceApplication.class, args);

	}
}
