package com.code.task.entity;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserRegDto {
    @NotBlank(message = "Username cannot be empty")
    @Pattern(regexp = "^[a-zA-Z][a-zA-Z0-9_]{5,11}$",message = "username consists alpha numeric")
    private String username;
    @NotBlank(message = "Phone number cannot be empty")
    @Pattern(regexp = "^[6-9]\\d{9}$",
            message = "Enter a valid 10-digit mobile number"
    )
    private String phone;
    @Email(message = "Invalid Email")
    private String email;
    @NotBlank(message = "Password cannot be empty")
    @Size(min = 6,max = 12,message = "Password contain 6 to 12")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).*$",message = "Password should alpha numeric & Special character")
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


}
