package com0.trello.controller;
import com0.trello.model.User;
import com0.trello.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/register")
    public User createUser(@RequestBody User user) throws Exception{
        return userService.createUser(user);
    }

    @PostMapping("/forgot")
    public String updatePassword(@RequestBody User user, @RequestParam String securityAnswer, @RequestParam String newPassword){
        return userService.updatePassword(user,securityAnswer,newPassword);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        // Get User's password and email.
        String email = user.getEmail();
        String password = user.getPassword();

        // Call the method of UserService for user authentication
        User userModel = userService.authenticateUser(email, password);

        if (userModel == null) {
            // User authentication failed, return an error response
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid email or password");
        }

        // User authentication is successful, you can generate a token or set a session, etc.
        // Do proper authentication and authorization handling here

        // Return a successful response
        return ResponseEntity.ok("Login successful");
    }

    @GetMapping("/getAll")
    public List<User> getAllUsers()
    {
        return userService.getAllUsers();
    }
}
