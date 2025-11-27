package com.example.springsecurity.service;

import com.example.springsecurity.config.UserInfoUserDetails;
import com.example.springsecurity.entity.UserInfo;
import com.example.springsecurity.repository.UserInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserInfoService implements UserDetailsService {

    @Autowired
    private UserInfoRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Tìm user trong DB dựa trên username
        Optional<UserInfo> userInfo = repository.findByName(username);

        // 2. Chuyển đổi từ Entity (UserInfo) sang UserDetails (UserInfoUserDetails)
        // Nếu không tìm thấy thì ném lỗi
        return userInfo.map(UserInfoUserDetails::new)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }

    // Hàm này dùng để thêm user mới vào Database (được gọi từ UserController)
    public String addUser(UserInfo userInfo) {
        // 1. Mã hóa mật khẩu trước khi lưu
        userInfo.setPassword(passwordEncoder.encode(userInfo.getPassword()));
        
        // 2. Lưu vào DB
        repository.save(userInfo);
        
        return "User added successfully";
    }
}