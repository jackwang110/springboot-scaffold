package com.yourcompany.project.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "User update request")
public class UserUpdateDTO {

    @Schema(description = "User ID", example = "1")
    @NotNull(message = "User ID cannot be null")
    private Long id;

    @Schema(description = "Real name", example = "John Doe")
    @Size(max = 50, message = "Real name length must be less than or equal to 50 characters")
    private String realName;

    @Schema(description = "Email", example = "john@example.com")
    @Email(message = "Invalid email format")
    private String email;

    @Schema(description = "Phone number", example = "13800138000")
    private String phone;

    @Schema(description = "Gender: 0-Female, 1-Male, 2-Other", example = "1")
    private Integer sex;

    @Schema(description = "Status: 0-Disabled, 1-Enabled", example = "1")
    private Integer status;

    @Schema(description = "Department ID", example = "D001")
    private String deptId;

    @Schema(description = "Position ID", example = "P001")
    private String postId;

    @Schema(description = "Role ID", example = "R001")
    private String roleId;

    @Schema(description = "Avatar URL", example = "https://example.com/avatar.jpg")
    private String avatar;
}
