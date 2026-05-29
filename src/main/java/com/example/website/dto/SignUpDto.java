package com.example.website.dto;

import lombok.Data;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Data
public class SignUpDto {
    
    @NotBlank(message = "Имя не может быть пустым")
    private String firstname;
    
    @NotBlank(message = "Фамилия не может быть пустой")
    private String lastname;
    
    @NotBlank(message = "Email не может быть пустым")
    @Email(message = "Некорректный email")
    private String email;
    
    @NotBlank(message = "Пароль не может быть пустым")
    @Size(min = 6, message = "Пароль должен содержать минимум 6 символов")
    private String password;
}
