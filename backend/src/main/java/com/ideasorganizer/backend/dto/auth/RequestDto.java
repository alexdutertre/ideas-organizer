package com.ideasorganizer.backend.dto.auth;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RequestDto {
    private String username;
    private String email;
    private String password;
}
