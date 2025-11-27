package com0.trello.controller;
import com0.trello.model.Board;
import com0.trello.model.User;
import com0.trello.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3003")
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping("/save")
    public String createUser(@RequestBody User user){
        String response = userService.createUser(user);
        return response;
    }
//
//    @GetMapping("/fetch")
//    public List<User> fetchAllUsers(){
//        userService.fetch
//    }
}
