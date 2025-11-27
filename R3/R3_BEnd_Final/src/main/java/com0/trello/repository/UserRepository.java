package com0.trello.repository;

import com0.trello.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    //String updatePassword(User user,String newPassword);
    //User findById(int id);
    //User findByFirstName(String first_name);
    //User findByLastName(String last_name);

    User findByEmail(String email);
}
