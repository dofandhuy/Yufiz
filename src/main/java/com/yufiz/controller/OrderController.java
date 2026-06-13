package com.yufiz.controller;

import com.yufiz.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/orders")
@CrossOrigin(origins = "*") // Tránh lỗi chặn CORS khi gọi từ React/Vue/HTML sang
public class OrderController {

    @Autowired
    private OrderService orderService;

    // API tiếp nhận link từ ô dán link của khách hàng
    @PostMapping("/parse")
    public Map<String, Object> parseXianyuLink(@RequestBody Map<String, String> requestBody) {
        String url = requestBody.get("url");
        return orderService.calculateAndParseLink(url);
    }
}