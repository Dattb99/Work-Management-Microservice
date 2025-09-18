package com.bkacad.thuchanh.service_quanly_nguoidung.config;

import com.bkacad.thuchanh.service_quanly_nguoidung.entity.User;
import com.bkacad.thuchanh.service_quanly_nguoidung.entity.Role;
import com.bkacad.thuchanh.service_quanly_nguoidung.entity.Status;
import com.bkacad.thuchanh.service_quanly_nguoidung.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class ApplicationInitConfig {
    @Autowired
    PasswordEncoder passwordEncoder;
    @Bean
    ApplicationRunner applicationRunner(UserRepository userRepository) {
        return args -> {
            // check xem có admin chưa
            if (userRepository.findByUsername("ADMIN") == null) {
                User user = User.builder()
                        .username("admin")
                        .password(passwordEncoder.encode("ADMIN"))
                        .role(Role.ADMIN)
                        .email("abch@gmail.com")
                        .status(Status.ACTIVE)
                        .fullName("admin")
                        .phone("123456789")
                        .build();
                userRepository.save(user);
            }
        };
    }

}
