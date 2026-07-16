package com.code.task.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.Length;

public class BlogRequestDto {
    @NotBlank(message = "username cannot be empty")
    @Pattern(regexp = "^[a-zA-Z0-9]{5,15}$",message = "Username must be alpha numeric and 5 to 15 as length")
    private String username;
    @NotBlank(message = "Title cannot be empty")
    @Pattern(regexp = "^[a-zA-Z ]{10,15}$",message = "Title does not contain digits and short title only allowed")
    private String title;
    @NotBlank(message = "Description cannot be empty")
    @Length
    private String description;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
