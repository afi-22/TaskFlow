package com0.trello.controller;
import com0.trello.model.User;
import com0.trello.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping("/save")
    public String createUser(@RequestBody User user){
        return userService.createUser(user);
    }

    @PostMapping("/forgot")
    public String updatePassword(@RequestBody User user, @RequestParam String securityAnswer, @RequestParam String newPassword){
        return userService.updatePassword(user,securityAnswer,newPassword);
    }
}
