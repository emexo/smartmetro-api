package com.smartmetro.repository;

import com.smartmetro.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {

    User findByUserId(int userId);

    @Query("{'email': ?0}")
    Optional<User> findByEmail(String email);

}
