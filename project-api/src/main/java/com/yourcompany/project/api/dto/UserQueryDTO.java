package com.yourcompany.project.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "User query parameters")
public class UserQueryDTO extends PageRequest {

    @Schema(description = "Username", example = "john")
    private String username;

    @Schema(description = "Real name", example = "John")
    private String realName;

    @Schema(description = "Email", example = "john@example.com")
    private String email;

    @Schema(description = "Phone number", example = "13800138000")
    private String phone;

    @Schema(description = "Status: 0-Disabled, 1-Enabled", example = "1")
    private Integer status;

    @Schema(description = "Gender: 0-Female, 1-Male, 2-Other", example = "1")
    private Integer sex;

    @Schema(description = "Department ID", example = "D001")
    private String deptId;

    @Schema(description = "Start time", example = "2024-01-01 00:00:00")
    private String startTime;

    @Schema(description = "End time", example = "2024-12-31 23:59:59")
    private String endTime;
}
