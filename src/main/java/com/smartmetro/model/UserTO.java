package com.smartmetro.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@Setter
public class UserTO {
    private int userId;

    private String name;

    private String email;

    private  String password;

    private String role;

    private String phone;

    private String createdAt;
}
