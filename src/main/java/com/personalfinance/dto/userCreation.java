package com.personalfinance.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class userCreation {
    @NotNull(message = "Req filed")
    private String userName;
    private String name;
    private String password;
}
