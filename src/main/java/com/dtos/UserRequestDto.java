package com.dtos;


import lombok.Data;

@Data
public class UserRequestDto {
    private  String email;
    private  String pswd;
    private String role;
}
