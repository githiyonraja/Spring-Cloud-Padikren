package com.springcloud.insurance_policies.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class PolicyController {

    @Value("${server.port}")
    private String port;

    @GetMapping("/getPolicyDetails")
    public String getPolicyDetails() {
        return "Insurance Policy Details" + " from port: " + port;
    }

    @GetMapping("/validatePolicyId/{policyId}")
    public Boolean validatePolicyId(@PathVariable Integer policyId) {
        // Implement your validation logic here
        // For demonstration purposes, let's assume valid policy IDs are between 1 and 1000
        return policyId != null && policyId == 1;
    }
}
