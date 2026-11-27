package com.springcloud.insurance_client.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
public class InsuranceController {

    private RestTemplate template;

    public InsuranceController(RestTemplate template) {
        this.template = template;
    }

    @Value("${insurance.provider.url}")
    private String url;

    @GetMapping("/getPlan")
    public List<String> getPlans(){
        return template.getForObject(url,List.class);
    }
}
