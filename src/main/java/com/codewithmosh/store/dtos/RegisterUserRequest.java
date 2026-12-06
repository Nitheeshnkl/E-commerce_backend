package com.codewithmosh.store.dtos;


import lombok.Data;

// @Data=getter+setter+toString+hashcode()
@Data
public class RegisterUserRequest {

    private String name;
    private String email;
    private String password;
}
