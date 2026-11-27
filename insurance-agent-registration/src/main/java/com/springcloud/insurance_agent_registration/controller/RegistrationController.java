package com.springcloud.insurance_agent_registration.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import com.springcloud.insurance_agent_registration.service.RegistrationService;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/registration")
public class RegistrationController {

    private RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping("/invokeInsurancePolicies")
    public String invokeInsurancePolicies(){
        return registrationService.invokeInsurancePolicies();
    }

    @GetMapping("/registerPolicy/{policyId}")
    public String registerPolicy(@PathVariable Integer policyId){
        return registrationService.registerPolicy(policyId);
    }
}
