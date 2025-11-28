package com.codewithmosh.store.dtos;


import com.codewithmosh.store.validation.LowerCase;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterUserRequest {

    @NotBlank(message = "Name is required")
    @Size(max = 255, message = "Name must be less than 255 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    @LowerCase(message = "Email must be lower case")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6 , max = 25 , message = "Password characters should be between 6 to 25 characters Long")
    private String password;
}
