package com.yufiz.service;
import java.util.Optional;
import com.yufiz.entity.User;
import com.yufiz.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User registerNewUser(Map<String, String> userData) {
        String email = userData.get("email");
        String phone = userData.get("phone");

        // 1. Kiểm tra trùng lặp tài khoản
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email này đã được sử dụng trên hệ thống!");
        }
        if (userRepository.findByPhone(phone).isPresent()) {
            throw new RuntimeException("Số điện thoại này đã được đăng ký tài khoản!");
        }

        // 2. Tạo đối tượng User mới
        User newUser = new User();
        newUser.setFullName(userData.get("fullName"));
        newUser.setPhone(phone);
        newUser.setEmail(email);
        newUser.setPasswordHash(userData.get("password")); // Lưu tạm thô làm demo
        newUser.setRole("customer");
        newUser.setAddress(userData.get("address"));
        newUser.setZaloId(userData.get("zaloId"));

        // Vẫn giữ lại mã cá nhân phòng trường hợp sau này cần dùng đến
        String randomCode = "YUF-" + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
        newUser.setReferralCode(randomCode);
        newUser.setYufizPoints(0);


        return userRepository.save(newUser);
    }
    public User loginUser(String phoneOrEmail, String password) {
        Optional<User> userOpt = userRepository.findByPhone(phoneOrEmail);
        if (userOpt.isEmpty()) {
            userOpt = userRepository.findByEmail(phoneOrEmail);
        }

        // 2. Nếu không tìm thấy tài khoản nào khớp
        if (userOpt.isEmpty()) {
            throw new RuntimeException("Tài khoản không tồn tại trên hệ thống Yufiz!");
        }

        User user = userOpt.get();

        // 3. Kiểm tra mật khẩu (So khớp chuỗi thô để demo môn học nhanh gọn)
        if (!user.getPasswordHash().equals(password)) {
            throw new RuntimeException("Mật khẩu không chính xác, vui lòng thử lại!");
        }

        // Đăng nhập thành công, trả về thông tin User
        return user;
    }
}