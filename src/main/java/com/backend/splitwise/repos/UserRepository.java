package com.backend.splitwise.repos;

import com.backend.splitwise.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    User save(User user); //save is doing 'upsert' operation-> insert + update

    User findByPhoneNumber(String phoneNumber);
}
