package com0.trello.repository;

import com0.trello.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
//    User findAllByLast_name(String lastname);
//    User findAllById(int id);
//    User findAllByFirst_name(String firstname);
//    User findAllByEmail(String email);
//    User findAllByPassword(String password);
//    User findAllByUserName(String username);

}
