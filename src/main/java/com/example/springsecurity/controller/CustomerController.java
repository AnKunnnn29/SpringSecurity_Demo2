package com.example.springsecurity.controller;

import com.example.springsecurity.model.Customer;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CustomerController {

    // Tạo list dữ liệu cứng để test như trong hình
    final private List<Customer> customers = List.of(
        Customer.builder().id("001").name("Nguyễn Thành An").email("andeptrai@gmail.com").phoneNumber("09090909").build(),
        Customer.builder().id("002").name("Tấn Trung").email("thaygiaoba@gmail.com").phoneNumber("08080808").build()
    );

    // Endpoint không phân quyền, ai cũng vào được
    @GetMapping("/hello")
    public ResponseEntity<String> hello() {
        return ResponseEntity.ok("hello is Guest");
    }

    // Endpoint chỉ cho phép ADMIN truy cập
    // hasAuthority('ROLE_ADMIN') tương ứng với .roles("ADMIN") trong SecurityConfig
    @GetMapping("/customer/all")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<List<Customer>> getCustomerList() {
        List<Customer> list = this.customers;
        return ResponseEntity.ok(list);
    }

    // Endpoint chỉ cho phép USER truy cập
    @GetMapping("/customer/{id}")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<Customer> getCustomerById(@PathVariable("id") String id) {
        List<Customer> filteredCustomers = this.customers.stream()
                .filter(customer -> customer.getId().equals(id))
                .toList();
        
        // Trong code mẫu của bạn dùng .get(0), cần đảm bảo ID tồn tại nếu không sẽ lỗi
        // Để đơn giản theo hình, ta trả về phần tử đầu tiên tìm thấy
        if (!filteredCustomers.isEmpty()) {
             return ResponseEntity.ok(filteredCustomers.get(0));
        }
        return ResponseEntity.notFound().build();
    }
}