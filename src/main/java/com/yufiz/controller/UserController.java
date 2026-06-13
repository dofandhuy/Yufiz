package com.yufiz.controller;

import com.yufiz.entity.User;
import com.yufiz.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/users")
@CrossOrigin(origins = "*") // Chống lỗi block CORS khi gọi từ giao diện Frontend sang
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> registerUser(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        try {
            User registeredUser = userService.registerNewUser(request);
            response.put("status", "SUCCESS");
            response.put("message", "Đăng ký tài khoản Yufiz thành công rực rỡ!");
            response.put("userId", registeredUser.getUserId());
            response.put("yourReferralCode", registeredUser.getReferralCode());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", "FAILED");
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> loginUser(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        try {
            String username = request.get("username"); // Có thể là số điện thoại hoặc email
            String password = request.get("password");

            User user = userService.loginUser(username, password);

            response.put("status", "SUCCESS");
            response.put("message", "Đăng nhập hệ thống Yufiz thành công!");
            response.put("userId", user.getUserId());
            response.put("fullName", user.getFullName());
            response.put("role", user.getRole());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", "FAILED");
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}