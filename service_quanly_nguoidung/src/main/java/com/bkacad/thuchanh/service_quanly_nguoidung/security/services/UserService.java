package com.bkacad.thuchanh.service_quanly_nguoidung.security.services;

import com.bkacad.thuchanh.service_quanly_nguoidung.dto.response.UserResponseDto;

public interface UserService {
    UserResponseDto unlockUser(Long id);
    UserResponseDto lockUser(Long id);
    UserResponseDto getUserById(Long id);
}
