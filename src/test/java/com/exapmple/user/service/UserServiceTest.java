package com.exapmple.user.service;

import com.example.user.model.User;
import com.example.user.repository.UserRepository;
import com.example.user.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    private UserRepository userRepository;
    private UserService userService;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        userService = new UserService(userRepository);
    }

    @Test
    void testCreateUser() {
        User user = new User(null, "Alice", "alice@mail.com");
        User saved = new User(1L, "Alice", "alice@mail.com");

        when(userRepository.save(user)).thenReturn(saved);
        User result = userService.createUser(user);

        assertNotNull(result.getId());
        assertEquals("Alice", result.getName());
    }

    @Test
    void testGetAllUsers() {
        when(userRepository.findAll()).thenReturn(Arrays.asList(new User(1L, "Bob", "bob@mail.com")));

        List<User> result = userService.getAllUsers();

        assertEquals(1, result.size());
        assertEquals("Bob", result.get(0).getName());
    }

}
