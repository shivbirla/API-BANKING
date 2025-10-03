package com.opl.request;

import lombok.Data;

@Data
public class AuthResponse {
    private Long Id;
    private String token;
    private Integer status;
    private String msg;
    private String username;
}
