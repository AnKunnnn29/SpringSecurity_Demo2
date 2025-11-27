package com.example.springsecurity.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // Dùng để khai báo với Spring Boot rằng đây là 1 entity biểu diễn table trong db
@Data // Annotation này sẽ tự động khai báo getter và setter cho class
@AllArgsConstructor // Dùng để khai báo constructor với tất cả các properties
@NoArgsConstructor // Dùng để khai báo constructor rỗng không có param
public class UserInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String email;
    private String password;
    private String roles;
}