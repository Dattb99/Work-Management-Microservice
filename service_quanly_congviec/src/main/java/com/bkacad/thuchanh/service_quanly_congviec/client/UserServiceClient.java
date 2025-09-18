package com.bkacad.thuchanh.service_quanly_congviec.client;

import com.bkacad.thuchanh.service_quanly_congviec.dto.ResponseDto;
import com.bkacad.thuchanh.service_quanly_congviec.dto.UserResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(
        name = "service-quanly-nguoidung",
        configuration = com.bkacad.thuchanh.service_quanly_congviec.config.FeignAuthConfig.class
)
public interface UserServiceClient {

    @GetMapping("/api/employees/{id}")
    ResponseDto<UserResponseDto> getUserById(@PathVariable("id") Long id);

    @PutMapping("/api/employees/{id}/lock")
    ResponseDto<UserResponseDto> lockUser(@PathVariable("id") Long id);

    @PutMapping("/api/employees/{id}/unlock")
    ResponseDto<UserResponseDto> unlockUser(@PathVariable("id") Long id);
}
