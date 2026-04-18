package com.yourcompany.project.api.controller;

import com.yourcompany.project.api.dto.UserRegisterDTO;
import com.yourcompany.project.dao.entity.User;
import com.yourcompany.project.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserControllerTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    private User testUser;
    private UserRegisterDTO registerDTO;

    @BeforeEach
    public void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setUsername("testuser");
        testUser.setRealName("Test User");
        testUser.setEmail("test@example.com");
        testUser.setStatus(1);

        registerDTO = new UserRegisterDTO();
        registerDTO.setUsername("newuser");
        registerDTO.setPassword("password123");
        registerDTO.setRealName("New User");
        registerDTO.setEmail("newuser@example.com");
    }

    @Test
    public void testGetById_Success() {
        when(userService.getById(1L)).thenReturn(testUser);

        var result = userController.getById(1L);

        assertNotNull(result);
        assertEquals(HttpStatus.OK.value(), result.getCode());
        assertNotNull(result.getData());
        assertEquals("testuser", result.getData().getUsername());
        verify(userService, times(1)).getById(1L);
    }

    @Test
    public void testGetById_NotFound() {
        when(userService.getById(999L)).thenReturn(null);

        var result = userController.getById(999L);

        assertNotNull(result);
        assertEquals(HttpStatus.OK.value(), result.getCode());
        assertNotNull(result.getMessage());
        assertEquals("User not found", result.getMessage());
        verify(userService, times(1)).getById(999L);
    }

    @Test
    public void testGetByUsername_Success() {
        when(userService.getByUsername("testuser")).thenReturn(testUser);

        var result = userController.getByUsername("testuser");

        assertNotNull(result);
        assertEquals(HttpStatus.OK.value(), result.getCode());
        assertNotNull(result.getData());
        assertEquals("testuser", result.getData().getUsername());
        verify(userService, times(1)).getByUsername("testuser");
    }

    @Test
    public void testRegister_Success() {
        when(userService.register(any(User.class))).thenReturn(true);

        var result = userController.register(registerDTO);

        assertNotNull(result);
        assertEquals(HttpStatus.OK.value(), result.getCode());
        assertTrue(result.isSuccess());
        verify(userService, times(1)).register(any(User.class));
    }

    @Test
    public void testRegister_Failure() {
        when(userService.register(any(User.class))).thenReturn(false);

        var result = userController.register(registerDTO);

        assertNotNull(result);
        assertFalse(result.isSuccess());
        assertEquals("Registration failed", result.getMessage());
        verify(userService, times(1)).register(any(User.class));
    }

    @Test
    public void testDelete_Success() {
        when(userService.removeById(1L)).thenReturn(true);

        var result = userController.delete(1L);

        assertNotNull(result);
        assertEquals(HttpStatus.OK.value(), result.getCode());
        assertTrue(result.isSuccess());
        verify(userService, times(1)).removeById(1L);
    }

    @Test
    public void testDelete_Failure() {
        when(userService.removeById(999L)).thenReturn(false);

        var result = userController.delete(999L);

        assertNotNull(result);
        assertFalse(result.isSuccess());
        assertEquals("Deletion failed", result.getMessage());
        verify(userService, times(1)).removeById(999L);
    }
}
