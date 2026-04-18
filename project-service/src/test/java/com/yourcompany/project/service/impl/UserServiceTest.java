package com.yourcompany.project.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yourcompany.project.common.exception.BusinessException;
import com.yourcompany.project.dao.entity.User;
import com.yourcompany.project.dao.mapper.UserMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserServiceImpl userService;

    private User testUser;

    @BeforeEach
    public void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setUsername("testuser");
        testUser.setPassword("password123");
        testUser.setRealName("Test User");
        testUser.setEmail("test@example.com");
        testUser.setStatus(1);
    }

    @Test
    public void testGetById_Success() {
        when(userMapper.selectById(1L)).thenReturn(testUser);

        User result = userService.getById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("testuser", result.getUsername());
        verify(userMapper, times(1)).selectById(1L);
    }

    @Test
    public void testGetById_Null() {
        when(userMapper.selectById(999L)).thenReturn(null);

        User result = userService.getById(999L);

        assertNull(result);
        verify(userMapper, times(1)).selectById(999L);
    }

    @Test
    public void testGetByUsername_Success() {
        when(userMapper.selectByUsername("testuser")).thenReturn(testUser);

        User result = userService.getByUsername("testuser");

        assertNotNull(result);
        assertEquals("testuser", result.getUsername());
        verify(userMapper, times(1)).selectByUsername("testuser");
    }

    @Test
    public void testGetByUsername_Empty() {
        User result = userService.getByUsername("");

        assertNull(result);
        verify(userMapper, never()).selectByUsername(any());
    }

    @Test
    public void testSave_Success() {
        User newUser = new User();
        newUser.setUsername("newuser");
        newUser.setPassword("password123");

        when(userMapper.insert(any(User.class))).thenReturn(1);

        boolean result = userService.save(newUser);

        assertTrue(result);
        verify(userMapper, times(1)).insert(any(User.class));
    }

    @Test
    public void testSave_NullUser() {
        boolean result = userService.save(null);

        assertFalse(result);
        verify(userMapper, never()).insert(any());
    }

    @Test
    public void testUpdate_Success() {
        when(userMapper.updateById(any(User.class))).thenReturn(1);

        User updateUser = new User();
        updateUser.setId(1L);
        updateUser.setRealName("Updated Name");

        boolean result = userService.update(updateUser);

        assertTrue(result);
        verify(userMapper, times(1)).updateById(any(User.class));
    }

    @Test
    public void testUpdate_NullId() {
        User updateUser = new User();

        boolean result = userService.update(updateUser);

        assertFalse(result);
        verify(userMapper, never()).updateById(any());
    }

    @Test
    public void testRemoveById_Success() {
        when(userMapper.deleteById(1L)).thenReturn(1);

        boolean result = userService.removeById(1L);

        assertTrue(result);
        verify(userMapper, times(1)).deleteById(1L);
    }

    @Test
    public void testRemoveById_NullId() {
        boolean result = userService.removeById(null);

        assertFalse(result);
        verify(userMapper, never()).deleteById(any());
    }

    @Test
    public void testGetActiveUsers() {
        List<User> activeUsers = Arrays.asList(testUser);
        when(userMapper.selectList(any(LambdaQueryWrapper.class))).thenReturn(activeUsers);

        List<User> result = userService.getActiveUsers();

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(userMapper, times(1)).selectList(any(LambdaQueryWrapper.class));
    }

    @Test
    public void testRegister_Success() {
        User newUser = new User();
        newUser.setUsername("newuser");
        newUser.setPassword("password123");

        when(userMapper.selectByUsername("newuser")).thenReturn(null);
        when(userMapper.insert(any(User.class))).thenReturn(1);

        boolean result = userService.register(newUser);

        assertTrue(result);
        verify(userMapper, times(1)).selectByUsername("newuser");
        verify(userMapper, times(1)).insert(any(User.class));
    }

    @Test
    public void testRegister_UsernameAlreadyExists() {
        User newUser = new User();
        newUser.setUsername("existinguser");
        newUser.setPassword("password123");

        when(userMapper.selectByUsername("existinguser")).thenReturn(testUser);

        assertThrows(BusinessException.class, () -> {
            userService.register(newUser);
        });

        verify(userMapper, times(1)).selectByUsername("existinguser");
        verify(userMapper, never()).insert(any());
    }

    @Test
    public void testRegister_EmptyUsername() {
        User newUser = new User();
        newUser.setUsername("");
        newUser.setPassword("password123");

        assertThrows(BusinessException.class, () -> {
            userService.register(newUser);
        });

        verify(userMapper, never()).selectByUsername(any());
        verify(userMapper, never()).insert(any());
    }

    @Test
    public void testUpdatePassword_Success() {
        when(userMapper.selectById(1L)).thenReturn(testUser);
        when(userMapper.updateById(any(User.class))).thenReturn(1);

        boolean result = userService.updatePassword(1L, "password123", "newpassword");

        assertTrue(result);
        verify(userMapper, times(1)).selectById(1L);
        verify(userMapper, times(1)).updateById(any(User.class));
    }

    @Test
    public void testUpdatePassword_WrongOldPassword() {
        when(userMapper.selectById(1L)).thenReturn(testUser);

        assertThrows(BusinessException.class, () -> {
            userService.updatePassword(1L, "wrongpassword", "newpassword");
        });

        verify(userMapper, times(1)).selectById(1L);
        verify(userMapper, never()).updateById(any());
    }
}
