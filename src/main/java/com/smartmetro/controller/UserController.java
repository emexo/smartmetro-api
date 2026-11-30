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
    public ResponseEntity<List<UserTO>> findAll(){
        log.info("Inside the UserController.findAll");
        List<UserTO> userTOS;
        try{
            userTOS = userService.findAll();
            log.info("User count:{}", userTOS.size());
        } catch (UserNotFoundException ex){
            log.error("User details not found", ex);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception ex){
            log.error("Exception while fetching the user details", ex);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

        log.info("End of UserController.findAll");
        return new ResponseEntity<>(userTOS, HttpStatus.OK);
    }

}
