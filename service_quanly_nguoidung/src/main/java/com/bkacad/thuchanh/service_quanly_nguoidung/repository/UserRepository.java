package com.bkacad.thuchanh.service_quanly_nguoidung.repository;

import com.bkacad.thuchanh.service_quanly_nguoidung.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}

