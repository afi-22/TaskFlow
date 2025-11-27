package com0.trello;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com0.trello.model.User;
import com0.trello.repository.UserRepository;
import com0.trello.service.UserServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Collections;

public class UserTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateUser() {

        User user = new User();
        user.setId(1L);
        user.setFirst_name("John");
        user.setEmail("test@test.com");
        user.setPassword("12QWqw!!");
        user.setSecurityAnswer("original");

        when(userRepository.save(user)).thenReturn(user);

        User savedUser = userService.createUser(user);

        assertEquals(user, savedUser);
        verify(userRepository, times(1)).save(user);
    }

    @Test
    public void testUpdatePassword_CorrectAnswer() {
        User user = new User();
        user.setId(2L);
        user.setFirst_name("John");
        user.setEmail("test@test.com");
        user.setPassword("12QWqw!!");
        user.setSecurityAnswer("original");

        String newAnswer = "original"; // Correct security answer
        String newPassword = "newPassword123";

        when(userRepository.findById(2L)).thenReturn(Optional.of(user));

        String result = userService.updatePassword(user, newAnswer, newPassword);

        assertEquals("Password updated successfully", result);
        assertEquals(newPassword, user.getPassword());
        verify(userRepository, times(1)).findById(2L);
        verify(userRepository, times(1)).save(user);
    }

    @Test
    public void testUpdatePassword_IncorrectAnswer() {
        User user = new User();
        user.setId(2L);
        user.setFirst_name("John");
        user.setEmail("test@test.com");
        user.setPassword("12QWqw!!");
        user.setSecurityAnswer("original");

        String newAnswer = "incorrect"; // Correct security answer
        String newPassword = "newPassword123";

        when(userRepository.findById(2L)).thenReturn(Optional.of(user));

        String result = userService.updatePassword(user, newAnswer, newPassword);

        assertEquals("Security question answer is incorrect", result);
        assertEquals("12QWqw!!", user.getPassword());
        verify(userRepository, times(0)).save(user);
    }

    @Test
    public void testUpdatePassword_UserNotFound() {
        User user = new User();
        user.setId(2L);
        user.setFirst_name("John");
        user.setEmail("test@test.com");
        user.setPassword("12QWqw!!");
        user.setSecurityAnswer("original");

        String securityAnswer = "answer123";
        String newPassword = "newPassword123";

        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        String result = userService.updatePassword(user, securityAnswer, newPassword);

        assertEquals("User not found", result);
        verify(userRepository, times(0)).save(user); // save() should not be called
    }

    // Write similar test methods for other methods in the UserServiceImpl class

    @Test
    public void testAuthenticateUser_ValidAuthentication() {
        String email = "test@test.com";
        String password = "12QWqw!!";

        User user = new User();
        user.setEmail(email);
        user.setPassword(password);

        when(userRepository.findByEmail(email)).thenReturn(user);

        User authenticatedUser = userService.authenticateUser(email, password);

        assertEquals(email, authenticatedUser.getEmail());
        assertEquals(password, authenticatedUser.getPassword());

        verify(userRepository, times(1)).findByEmail(email);
    }

    @Test
    public void testAuthenticateUser_InvalidEmail() {
        String email = "invalid@test.com";
        String password = "12QWqw!!";

        when(userRepository.findByEmail(email)).thenReturn(null);

        User authenticatedUser = userService.authenticateUser(email, password);

        assertNull(authenticatedUser);

        verify(userRepository, times(1)).findByEmail(email);
    }

    @Test
    public void testAuthenticateUser_IncorrectPassword() {
        // Test data setup
        String email = "test@test.com";
        String password = "12QWqw!!";

        User user = new User();
        user.setEmail(email);
        user.setPassword("wrongpassword");

        when(userRepository.findByEmail(email)).thenReturn(user);

        User authenticatedUser = userService.authenticateUser(email, password);

        assertNull(authenticatedUser);
        verify(userRepository, times(1)).findByEmail(email);
    }

    @Test
    public void testFetchAllUsers_EmptyList() {
        when(userRepository.findAll()).thenReturn(Collections.emptyList());

        List<User> users = userService.fetchAllUsers();

        assertTrue(users.isEmpty());

        verify(userRepository, times(1)).findAll();
    }

    @Test
    public void testFetchAllUsers_Exception() {
        when(userRepository.findAll()).thenThrow(new RuntimeException("Database connection error"));

        List<User> users = userService.fetchAllUsers();

        assertTrue(users.isEmpty());

        verify(userRepository, times(1)).findAll();
    }

    @Test
    public void testGetAllUsers_EmptyList() {
        when(userRepository.findAll()).thenReturn(Collections.emptyList());

        List<User> users = userService.getAllUsers();

        assertTrue(users.isEmpty());

        verify(userRepository, times(1)).findAll();
    }

    @Test
    public void testGetAllUsers_NonEmptyList() {
        List<User> userList = new ArrayList<>();
        User user1 = new User();
        user1.setId(1L);
        user1.setFirst_name("new");
        user1.setLast_name("new");
        user1.setEmail("new@new.com");
        user1.setPassword("password");
        user1.setUserName("newnew");
        userList.add(user1);

        when(userRepository.findAll()).thenReturn(userList);

        List<User> users = userService.getAllUsers();

        assertEquals(userList.size(), users.size());
        assertTrue(users.containsAll(userList));

        verify(userRepository, times(1)).findAll();
    }








}
