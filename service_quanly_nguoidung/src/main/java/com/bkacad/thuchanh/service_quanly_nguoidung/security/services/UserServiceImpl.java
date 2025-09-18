package com.bkacad.thuchanh.service_quanly_nguoidung.security.services;

import com.bkacad.thuchanh.service_quanly_nguoidung.dto.response.UserResponseDto;
import com.bkacad.thuchanh.service_quanly_nguoidung.entity.Role;
import com.bkacad.thuchanh.service_quanly_nguoidung.entity.Status;
import com.bkacad.thuchanh.service_quanly_nguoidung.entity.User;
import com.bkacad.thuchanh.service_quanly_nguoidung.exception.AppException;
import com.bkacad.thuchanh.service_quanly_nguoidung.exception.ErrorCode;
import com.bkacad.thuchanh.service_quanly_nguoidung.mapper.UserMapper;
import com.bkacad.thuchanh.service_quanly_nguoidung.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Helper để check role an toàn
    private void checkRole(User user, Role expectedRole) {
        Role userRole;
        try {
            userRole = Role.valueOf(user.getRole().name().toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid role in DB: " + user.getRole());
        }
        if (userRole != expectedRole) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not allowed to perform this action.");
        }
    }


    @Override
    public UserResponseDto unlockUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
        checkRole(user, Role.EMPLOYEE);
        user.setStatus(Status.ACTIVE);
        return userMapper.toResponseDto(userRepository.save(user));
    }


    @Override
    public UserResponseDto lockUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy nhân viên."));
        checkRole(user, Role.EMPLOYEE); // dùng helper
        user.setStatus(Status.INACTIVE);
        return userMapper.toResponseDto(userRepository.save(user));
    }


    @Override
    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy nhân viên."));
        return userMapper.toResponseDto(user);
    }


    public void signup(String username, String password) {
        User user = userRepository.findByUsername(username);
        if (user == null) {
            User newUser = new User();
            newUser.setUsername(username);
            newUser.setPassword(passwordEncoder.encode(password));
            newUser.setRole(Role.ADMIN);
            newUser.setStatus(Status.ACTIVE);
            userRepository.save(newUser);
        }
    }
}
