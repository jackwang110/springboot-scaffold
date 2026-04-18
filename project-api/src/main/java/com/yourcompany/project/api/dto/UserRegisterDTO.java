package com.yourcompany.project.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "User registration request")
public class UserRegisterDTO {

    @Schema(description = "Username", example = "john_doe")
    @NotBlank(message = "Username cannot be empty")
    @Size(min = 3, max = 20, message = "Username length must be between 3 and 20 characters")
    private String username;

    @Schema(description = "Password", example = "Password123!")
    @NotBlank(message = "Password cannot be empty")
    @Size(min = 6, max = 20, message = "Password length must be between 6 and 20 characters")
    private String password;

    @Schema(description = "Real name", example = "John Doe")
    @NotBlank(message = "Real name cannot be empty")
    @Size(max = 50, message = "Real name length must be less than or equal to 50 characters")
    private String realName;

    @Schema(description = "Email", example = "john@example.com")
    @Email(message = "Invalid email format")
    private String email;

    @Schema(description = "Phone number", example = "13800138000")
    private String phone;

    @Schema(description = "Gender: 0-Female, 1-Male, 2-Other", example = "1")
    private Integer sex;

    @Schema(description = "Department ID")
    private String deptId;

    @Schema(description = "Position ID")
    private String postId;

    @Schema(description = "Role ID")
    private String roleId;
}
