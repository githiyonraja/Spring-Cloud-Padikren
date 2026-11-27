package com.springcloud.insurance_provider.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Stream;

@RestController("/insurance-provider")
public class InsuranceController {

    @GetMapping("/getAllPlans")
    public List<String> getAllPlans(){
        return Stream.of("Premium","Gold","Platinum").toList();
    }
}
