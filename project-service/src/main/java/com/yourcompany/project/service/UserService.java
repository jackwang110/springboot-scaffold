package com.yourcompany.project.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yourcompany.project.dao.entity.User;

import java.util.List;

public interface UserService extends BaseService<User> {

    IPage<User> getUserPage(int pageNum, int pageSize, String username, Integer status);

    User getByUsername(String username);

    boolean register(User user);

    boolean updatePassword(Long userId, String oldPassword, String newPassword);

    List<User> getActiveUsers();

    int countByStatus(Integer status);
}
