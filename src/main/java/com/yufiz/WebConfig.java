package com.yufiz;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // Khi gõ đường dẫn /login, Spring Boot sẽ tự hiểu là muốn gọi file login.html ở thư mục static
        registry.addViewController("/login").setViewName("forward:/login.html");

        // Tiện tay cấu hình luôn: Nếu khách gõ mỗi localhost:8080 khơi khơi thì cũng tự nhảy vào trang login
        registry.addViewController("/").setViewName("forward:/login.html");
    }
}