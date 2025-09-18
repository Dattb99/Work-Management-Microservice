package com.bkacad.thuchanh.service_quanly_congviec.services;

import com.bkacad.thuchanh.service_quanly_congviec.model.Role;
import com.bkacad.thuchanh.service_quanly_congviec.model.User;
import com.bkacad.thuchanh.service_quanly_congviec.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public User saveUser(String username, String password, String role) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(encoder.encode(password));
        user.setRole(Role.valueOf(role));

        return userRepository.save(user);
    }
}
