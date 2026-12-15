package com.smartmetro.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
@Getter
@Setter
@Document(collection = "users")
public class User {
    @Id
    private String id;

    @Field("userId")
    private int userId;

    @Field("name")
    private String name;

    @Field("email")
    private String email;

    @Field("password")
    private  String password;

    @Field("role")
    private String role;

    @Field("phone")
    private String phone;

    @Field("createdAt")
    private String createdAt;
}
