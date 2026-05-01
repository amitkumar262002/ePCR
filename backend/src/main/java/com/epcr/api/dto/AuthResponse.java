package com.epcr.api.dto;

import com.epcr.api.model.Role;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponse {
    private String token;
    private String userId;
    private String name;
    private String email;
    private Role role;
    private String organizationId;
}
