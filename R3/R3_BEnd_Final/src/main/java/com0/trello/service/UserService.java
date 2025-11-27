package com0.trello.service;

import com0.trello.model.User;

import java.util.List;

public interface UserService {

    User createUser(User user);

    String updatePassword(User user,String securityAnswer,String newPassword);

    User authenticateUser(String email, String password);

    List<User> getAllUsers();
}
