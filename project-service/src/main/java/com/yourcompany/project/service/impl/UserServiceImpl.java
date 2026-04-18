package com.yourcompany.project.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yourcompany.project.common.exception.BusinessException;
import com.yourcompany.project.common.result.ResultCode;
import com.yourcompany.project.dao.entity.User;
import com.yourcompany.project.dao.mapper.UserMapper;
import com.yourcompany.project.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    @Override
    public UserMapper getBaseMapper() {
        return userMapper;
    }

    @Override
    public IPage<User> getUserPage(int pageNum, int pageSize, String username, Integer status) {
        Page<User> page = new Page<>(pageNum, pageSize);
        return userMapper.selectUserPage(page, username, status);
    }

    @Override
    public User getByUsername(String username) {
        if (!StringUtils.hasText(username)) {
            return null;
        }
        return userMapper.selectByUsername(username);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean register(User user) {
        if (user == null) {
            throw new BusinessException(ResultCode.INVALID_PARAMETER, "User cannot be null");
        }

        if (!StringUtils.hasText(user.getUsername())) {
            throw new BusinessException(ResultCode.INVALID_PARAMETER, "Username cannot be empty");
        }

        User existingUser = getByUsername(user.getUsername());
        if (existingUser != null) {
            throw new BusinessException(ResultCode.DATA_ALREADY_EXISTS, "Username already exists");
        }

        if (!StringUtils.hasText(user.getPassword())) {
            throw new BusinessException(ResultCode.INVALID_PARAMETER, "Password cannot be empty");
        }

        return save(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updatePassword(Long userId, String oldPassword, String newPassword) {
        if (userId == null) {
            throw new BusinessException(ResultCode.INVALID_PARAMETER, "User ID cannot be null");
        }

        if (!StringUtils.hasText(oldPassword) || !StringUtils.hasText(newPassword)) {
            throw new BusinessException(ResultCode.INVALID_PARAMETER, "Password cannot be empty");
        }

        User user = getById(userId);
        if (user == null) {
            throw new BusinessException(ResultCode.DATA_NOT_FOUND, "User not found");
        }

        if (!oldPassword.equals(user.getPassword())) {
            throw new BusinessException(ResultCode.BUSINESS_ERROR, "Old password is incorrect");
        }

        user.setPassword(newPassword);
        return update(user);
    }

    @Override
    public List<User> getActiveUsers() {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getStatus, 1);
        return userMapper.selectList(wrapper);
    }

    @Override
    public int countByStatus(Integer status) {
        return userMapper.countByStatus(status);
    }
}
