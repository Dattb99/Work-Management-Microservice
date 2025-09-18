package com.bkacad.thuchanh.service_quanly_nguoidung.dto.response;

import com.bkacad.thuchanh.service_quanly_nguoidung.entity.Role;
import com.bkacad.thuchanh.service_quanly_nguoidung.entity.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto {
    private Long id;
    private String username;
    private String fullName;
    private String email;
    private String phone;
    private Role role;
    private Status status;
}

