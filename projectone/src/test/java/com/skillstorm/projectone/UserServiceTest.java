package com.skillstorm.projectone;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.skillstorm.projectone.enums.UserRole;
import com.skillstorm.projectone.models.User;
import com.skillstorm.projectone.repositories.UserRepository;
import com.skillstorm.projectone.services.UserService;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository repository;

    @InjectMocks
    private UserService service;

    private User user;

    @BeforeEach
    public void setup() {
        user = new User();
        user.setId(1);
        user.setUserEmail("john.doe@test.com");
        user.setPassword("password123");
        user.setUserRole(UserRole.USER);
        user.setFirstName("John");
        user.setLastName("Doe");
    }

    @Test
    public void testGetAllUsers() {
        when(repository.findAll()).thenReturn(List.of(user));

        List<User> result = service.getAllUsers();

        assertEquals(1, result.size());
        assertEquals("john.doe@test.com", result.get(0).getUserEmail());
        verify(repository, times(1)).findAll();
    }

    @Test
    public void testGetUserById_Found() {
        when(repository.findById(1)).thenReturn(Optional.of(user));

        User result = service.getUserById(1);

        assertNotNull(result);
        assertEquals("john.doe@test.com", result.getUserEmail());
    }

    @Test
    public void testGetUserById_NotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        User result = service.getUserById(99);

        assertNull(result);
    }

    @Test
    public void testCreateUser() {
        when(repository.save(user)).thenReturn(user);

        User result = service.createUser(user);

        assertNotNull(result);
        assertEquals("john.doe@test.com", result.getUserEmail());
        verify(repository, times(1)).save(user);
    }

    @Test
    public void testLogin_Success() {
        when(repository.findByUserEmail("john.doe@test.com")).thenReturn(user);

        User result = service.login("john.doe@test.com", "password123");

        assertNotNull(result);
        assertEquals("john.doe@test.com", result.getUserEmail());
    }

    @Test
    public void testLogin_WrongPassword() {
        when(repository.findByUserEmail("john.doe@test.com")).thenReturn(user);

        User result = service.login("john.doe@test.com", "wrongpassword");

        assertNull(result);
    }

    @Test
    public void testLogin_UserNotFound() {
        when(repository.findByUserEmail("unknown@test.com")).thenReturn(null);

        User result = service.login("unknown@test.com", "password123");

        assertNull(result);
    }
}