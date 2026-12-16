package com.smartmetro.service;

import com.smartmetro.entity.User;
import com.smartmetro.exception.UserNotFoundException;
import com.smartmetro.mapper.UserMapper;
import com.smartmetro.model.UserTO;
import com.smartmetro.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class UserServiceImpl implements  UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    /**
     * This method is used to get all the users from the database.
     * @return List of UserTO
     * @throws UserNotFoundException if no users are found in the database.
     */
    @Override
    public List<UserTO> findAll() throws UserNotFoundException {
        log.info("Inside the UserServiceImpl.findAll()");
        List<User> users = userRepository.findAll();

        if (users.isEmpty()) {
            log.error("User not found");
            throw new UserNotFoundException("User not found");
        }

        List<UserTO> userTOList = users.stream()
                .map(userMapper::toUserTO)
                .toList();

        log.info("Returning userTOList: {}", userTOList.size());
        return userTOList;
    }

    @Override
    public UserTO findById(String id) throws UserNotFoundException {
        log.info("Inside the UserServiceImpl.findById()");
        User user = userRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("User not found with id: {}", id);
                    return new UserNotFoundException("User not found with id: " + id);
                });

        UserTO userTO = userMapper.toUserTO(user);
        log.info("Returning userTO by id: {}", userTO);
        return userTO;
    }

    @Override
    public UserTO findByEmail(String email) throws UserNotFoundException {
        log.info("Inside the UserServiceImpl.findByEmail()");
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> {
                    log.error("User not found with email: {}", email);
                    return new UserNotFoundException("User not found with email: " + email);
                });

        UserTO userTO = userMapper.toUserTO(user);
        log.info("Returning userTO by email: {}", userTO);
        return userTO;
    }
}
