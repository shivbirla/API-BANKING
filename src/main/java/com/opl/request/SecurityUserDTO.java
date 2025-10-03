package com.opl.request;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SecurityUserDTO {
    private Long id;
    private String username;
    private String password; // Only used for registration/password update DTOs
    private String role;
}
