package com.springcloud.insurance_agent_registration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients 
public class InsuranceAgentRegistrationApplication {

	public static void main(String[] args) {
		SpringApplication.run(InsuranceAgentRegistrationApplication.class, args);
	}

}
