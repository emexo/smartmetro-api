package com.smartmetro.controller;


import com.smartmetro.exception.UserNotFoundException;
import com.smartmetro.model.UserTO;
import com.smartmetro.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // http://localhost:9090/api/v1/users GET
    @GetMapping
    public ResponseEntity<List<UserTO>> findAll() throws UserNotFoundException{
        log.info("Inside the UserController.findAll");
        List<UserTO> userTOS = userService.findAll();
        log.info("User count:{}", userTOS.size());

        log.info("End of UserController.findAll");
        return new ResponseEntity<>(userTOS, HttpStatus.OK);
    }

}
