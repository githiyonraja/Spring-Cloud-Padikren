package com.springcloud.insurance_agent_registration.service;
import com.springcloud.insurance_agent_registration.client.RegistrationClient;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {

    private final RegistrationClient registrationClient;

    public RegistrationService(RegistrationClient registrationClient) {
        this.registrationClient = registrationClient;
    }

    public String invokeInsurancePolicies(){
        return registrationClient.getPolicyDetails();
    }

    public String registerPolicy(Integer policyId){

        Boolean isValidPolicyId = registrationClient.validatePolicyId(policyId);
        if (isValidPolicyId) {
            return "Policy registered successfully";
        } else {
            return "Invalid policy ID";
        }
        
    }
}
