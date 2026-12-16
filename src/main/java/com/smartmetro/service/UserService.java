package com.smartmetro.service;

import com.smartmetro.exception.UserNotFoundException;
import com.smartmetro.model.UserTO;

import java.util.List;

public interface UserService {
    List<UserTO> findAll()  throws UserNotFoundException;

    UserTO findById(String id) throws UserNotFoundException;

    UserTO findByEmail(String email) throws UserNotFoundException;
}
