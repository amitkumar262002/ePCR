package com.epcr.api.security;

import com.epcr.api.model.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AppUserPrincipal {
    private String userId;
    private String organizationId;
    private Role role;
}
