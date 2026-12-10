package org.example.login.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
    @NotBlank(message = "Username cannot be empty")
    @Size(min = 3, max = 50)
    String name;
    @NotBlank(message = "Password cannot be empty")
    @Size(min = 8, max = 100)
    String password;
    @NotBlank(message = "Confirm password cannot be empty")
    String confirmPassword;




}
