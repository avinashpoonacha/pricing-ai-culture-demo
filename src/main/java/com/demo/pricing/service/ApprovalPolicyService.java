package com.demo.pricing.service;

import org.springframework.stereotype.Service;

@Service
public class ApprovalPolicyService {

    public boolean requiresApproval(double finalPrice) {
        return finalPrice > 500.0;
    }
}
