package com.springcloud.insurance_feign_client.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springcloud.insurance_feign_client.client.UserClient;
import com.springcloud.insurance_feign_client.dto.UserResponse;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserClient userClient;

    public UserController(UserClient userClient) {
        this.userClient = userClient;
    }

    @GetMapping("/findAllUsers")
    public List<UserResponse> getAllUsers() {
        return userClient.getUsers();
    }

}
