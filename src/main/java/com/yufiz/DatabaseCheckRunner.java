package com.yufiz;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import javax.sql.DataSource;
import java.sql.Connection;

@Component
public class DatabaseCheckRunner implements CommandLineRunner {

    @Autowired
    private DataSource dataSource;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("====================================================");
        System.out.println("🔄 YUFIZ SYSTEM: ĐANG KIỂM TRA KẾT NỐI DATABASE...");
        System.out.println("====================================================");

        try (Connection connection = dataSource.getConnection()) {
            if (connection != null && !connection.isClosed()) {
                System.out.println("🎉 🎉 🎉 KẾT NỐI ĐẾN POSTGRESQL THÀNH CÔNG RỰC RỠ!");
                System.out.println("📊 Tên Database: " + connection.getCatalog());
                System.out.println("====================================================");
            }
        } catch (Exception e) {
            System.out.println("❌ LỖI KẾT NỐI DATABASE NGHIÊM TRỌNG!");
            System.out.println("Chi tiết: " + e.getMessage());
            System.out.println("====================================================");
        }
    }
}