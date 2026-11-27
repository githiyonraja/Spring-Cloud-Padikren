package com.springcloud.insurance_feign_client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class InsuranceFeignClientApplication {

	public static void main(String[] args) {
		SpringApplication.run(InsuranceFeignClientApplication.class, args);
	}

}
