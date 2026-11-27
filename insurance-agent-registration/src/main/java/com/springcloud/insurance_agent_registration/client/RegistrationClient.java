package com.springcloud.insurance_agent_registration.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name = "insurance-policies")
public interface RegistrationClient {

    @GetMapping("/getPolicyDetails")
    public String getPolicyDetails();

    @GetMapping("/validatePolicyId/{policyId}")
    public Boolean validatePolicyId(@PathVariable Integer policyId);
}
