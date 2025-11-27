package com.example.springsecurity.controller;

import com.example.springsecurity.entity.UserInfo;
import com.example.springsecurity.service.UserInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Bạn có thể dùng @RequiredArgsConstructor của Lombok để thay thế @Autowired,
// nhưng để đơn giản và dễ debug, mình dùng @Autowired truyền thống.
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserInfoService service;

    // API thêm user mới: POST http://localhost:8080/user/new
    @PostMapping("/new")
    public String addNewUser(@RequestBody UserInfo userInfo) {
        return service.addUser(userInfo);
    }
}