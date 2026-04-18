package com.yourcompany.project.api.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yourcompany.project.api.dto.UserQueryDTO;
import com.yourcompany.project.api.dto.UserRegisterDTO;
import com.yourcompany.project.api.dto.UserUpdateDTO;
import com.yourcompany.project.api.dto.UserVO;
import com.yourcompany.project.common.result.Result;
import com.yourcompany.project.common.utils.BeanUtil;
import com.yourcompany.project.dao.entity.User;
import com.yourcompany.project.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Tag(name = "User Management", description = "User related APIs")
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @Operation(summary = "Get user by ID")
    @GetMapping("/{id}")
    public Result<UserVO> getById(@Parameter(description = "User ID") @PathVariable Long id) {
        User user = userService.getById(id);
        if (user == null) {
            return Result.error("User not found");
        }
        return Result.success(convertToVO(user));
    }

    @Operation(summary = "Get user by username")
    @GetMapping("/username/{username}")
    public Result<UserVO> getByUsername(@Parameter(description = "Username") @PathVariable String username) {
        User user = userService.getByUsername(username);
        if (user == null) {
            return Result.error("User not found");
        }
        return Result.success(convertToVO(user));
    }

    @Operation(summary = "Query users with pagination")
    @GetMapping
    public Result<IPage<UserVO>> queryPage(@Valid UserQueryDTO queryDTO) {
        IPage<User> page = userService.getUserPage(
                queryDTO.getPageNum(),
                queryDTO.getPageSize(),
                queryDTO.getUsername(),
                queryDTO.getStatus()
        );

        IPage<UserVO> voPage = page.convert(this::convertToVO);
        return Result.success(voPage);
    }

    @Operation(summary = "Get all active users")
    @GetMapping("/active")
    public Result<List<UserVO>> getActiveUsers() {
        List<User> users = userService.getActiveUsers();
        List<UserVO> voList = users.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        return Result.success(voList);
    }

    @Operation(summary = "Register new user")
    @PostMapping("/register")
    public Result<Void> register(@Valid @RequestBody UserRegisterDTO registerDTO) {
        User user = BeanUtil.copyProperties(registerDTO, User.class);
        user.setStatus(1);
        boolean success = userService.register(user);
        return success ? Result.success() : Result.error("Registration failed");
    }

    @Operation(summary = "Update user")
    @PutMapping("/{id}")
    public Result<Void> update(
            @Parameter(description = "User ID") @PathVariable Long id,
            @Valid @RequestBody UserUpdateDTO updateDTO) {
        User user = userService.getById(id);
        if (user == null) {
            return Result.error("User not found");
        }

        BeanUtil.copyProperties(updateDTO, user);
        boolean success = userService.update(user);
        return success ? Result.success() : Result.error("Update failed");
    }

    @Operation(summary = "Delete user")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@Parameter(description = "User ID") @PathVariable Long id) {
        boolean success = userService.removeById(id);
        return success ? Result.success() : Result.error("Deletion failed");
    }

    @Operation(summary = "Get user count by status")
    @GetMapping("/count")
    public Result<Integer> countByStatus(@Parameter(description = "Status: 0-Disabled, 1-Enabled") @RequestParam Integer status) {
        int count = userService.countByStatus(status);
        return Result.success(count);
    }

    private UserVO convertToVO(User user) {
        UserVO vo = BeanUtil.copyProperties(user, UserVO.class);
        if (vo.getPhone() != null && vo.getPhone().length() == 11) {
            vo.setPhone(vo.getPhone().substring(0, 3) + "****" + vo.getPhone().substring(7));
        }
        return vo;
    }
}
