package com.bkacad.thuchanh.service_quanly_nguoidung.mapper;

import com.bkacad.thuchanh.service_quanly_nguoidung.dto.response.UserResponseDto;
import com.bkacad.thuchanh.service_quanly_nguoidung.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponseDto toResponseDto(User user);
}

