package com.bkacad.thuchanh.service_quanly_nguoidung.controller;

import com.bkacad.thuchanh.service_quanly_nguoidung.dto.response.ResponseDto;
import com.bkacad.thuchanh.service_quanly_nguoidung.dto.response.UserResponseDto;
import com.bkacad.thuchanh.service_quanly_nguoidung.security.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    //  Mở khóa nhân viên - chỉ ADMIN mới được
    @PutMapping("/{id}/unlock")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseDto<UserResponseDto>> unlockEmployee(@PathVariable Long id) {
        UserResponseDto dto = userService.unlockUser(id);
        return ResponseEntity.ok(new ResponseDto<>(200, "Mở khóa tài khoản nhân viên thành công!", dto));
    }

    //  Khóa nhân viên - chỉ ADMIN mới được
    @PutMapping("/{id}/lock")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseDto<UserResponseDto>> lockEmployee(@PathVariable Long id) {
        UserResponseDto dto = userService.lockUser(id);
        return ResponseEntity.ok(new ResponseDto<>(200, "Khóa tài khoản nhân viên thành công!", dto));
    }

    //  Lấy thông tin nhân viên - ADMIN và chính chủ đều được
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<ResponseDto<UserResponseDto>> getEmployeeById(@PathVariable Long id) {
        UserResponseDto dto = userService.getUserById(id);
        return ResponseEntity.ok(new ResponseDto<>(200, "Lấy thông tin nhân viên thành công!", dto));
    }
}
