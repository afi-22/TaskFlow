package com0.trello.service;
import com0.trello.model.User;
import com0.trello.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class UserService {
    @Autowired
    UserRepository userRepository;
    public String createUser(User user){
        String first_name;
        String last_name;
        String email;
        String password;
        String userName;
        userRepository.save(user);
        return "Data for the user has been successfully created!";


    }

//    public List<User> fetchAllCustomers(){
//
//    }


}
