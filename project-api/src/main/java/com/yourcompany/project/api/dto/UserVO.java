package com.yourcompany.project.api.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(description = "User view object")
public class UserVO {

    @Schema(description = "User ID", example = "1")
    private Long id;

    @Schema(description = "Username", example = "john_doe")
    private String username;

    @Schema(description = "Real name", example = "John Doe")
    private String realName;

    @Schema(description = "Email", example = "john@example.com")
    private String email;

    @Schema(description = "Phone number", example = "138****8000")
    private String phone;

    @Schema(description = "Avatar URL", example = "https://example.com/avatar.jpg")
    private String avatar;

    @Schema(description = "Status: 0-Disabled, 1-Enabled", example = "1")
    private Integer status;

    @Schema(description = "Gender: 0-Female, 1-Male, 2-Other", example = "1")
    private Integer sex;

    @Schema(description = "Department ID", example = "D001")
    private String deptId;

    @Schema(description = "Position ID", example = "P001")
    private String postId;

    @Schema(description = "Role ID", example = "R001")
    private String roleId;

    @Schema(description = "Create time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @Schema(description = "Update time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @Schema(description = "Remark")
    private String remark;
}
