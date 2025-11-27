package com.example.springsecurity.repository;

import com.example.springsecurity.entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository // Đánh dấu đây là một Bean Repository để Spring quản lý
public interface UserInfoRepository extends JpaRepository<UserInfo, Integer> {
    
    // Phương thức tìm kiếm UserInfo dựa trên tên (username)
    // Spring Data JPA sẽ tự động generate câu lệnh SQL dựa trên tên hàm "findByName"
    Optional<UserInfo> findByName(String username);
}