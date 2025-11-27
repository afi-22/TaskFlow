package com0.trello.service;
import com0.trello.model.User;
import com0.trello.repository.UserRepository;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Collections;


@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public User createUser(User user){
        String first_name;
        String last_name;
        String email;
        String password;
        String userName;
     //   userRepository.save(user);
        return userRepository.save(user);


    }

    //Find user in database
    public String updatePassword(User user, String securityAnswer, String newPassword) {
        //Find the user by Id in the database

        Optional<User> optionalUser = userRepository.findById(user.getId());
        //If the user is present in the database
        if (optionalUser.isPresent()) {
            User user1 = optionalUser.get();
            String answer = user1.getSecurityAnswer();

            if (securityAnswer.equals(answer)) {
                user1.setPassword(newPassword);
                userRepository.save(user1);
                return "Password updated successfully";
            } else {
                return "Security question answer is incorrect";
            }
        } else {
            return "User not found";
        }
    }

    @Override
    public User authenticateUser(String email, String password) {
        User user = userRepository.findByEmail(email);

        if (user == null || !password.equals(user.getPassword())) {
            return null;
        }
        return user;
    }

    public List<User> fetchAllUsers(){

        try {
            return userRepository.findAll();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
/*
    public void authentication(ServletRequest request, ServletResponse response) throws IOException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String url = httpRequest.getRequestURI();

        // Check if the user is trying to access login, signup, or forgot password pages
        if (url.contains("/login")) {
            httpResponse.sendRedirect("/login");
            return;
        } else if (url.contains("/signup")) {
            httpResponse.sendRedirect("/signup");
            return;
        } else if (url.contains("/forgot-password")) {
            httpResponse.sendRedirect("/forgot-password");
            return;
        }


        // Get the session variable and check if the user is authenticated
        if(httpRequest.getSession().getAttribute("user") == null){
            //If not redirect to error page
            httpResponse.sendRedirect("/error");
        }else{
            //If user is authenticated redirect to board page
            httpResponse.sendRedirect("/board");
        }
    }
    */

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}

