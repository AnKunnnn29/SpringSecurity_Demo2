package com.example.springsecurity.service;

import com.example.springsecurity.entity.UserInfo;
import com.example.springsecurity.repository.UserInfoRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public record UserService(UserInfoRepository repository, 
                          PasswordEncoder passwordEncoder) {

    public String addUser(UserInfo userInfo) {
        // Mã hóa mật khẩu trước khi lưu vào DB
        userInfo.setPassword(passwordEncoder.encode(userInfo.getPassword()));
        
        // Lưu user vào repository
        repository.save(userInfo);
        
        return "Thêm user thành công!";
    }
}