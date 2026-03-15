package com.demo.pricing.security;

import com.demo.pricing.model.UserContext;
import org.springframework.stereotype.Service;

@Service
public class AuthorizationService {

    public boolean canOverrideApproval(UserContext userContext) {
        return userContext != null && userContext.isAdmin();
    }
}
