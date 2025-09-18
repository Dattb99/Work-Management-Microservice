package com.bkacad.thuchanh.service_quanly_congviec.repository;

import com.bkacad.thuchanh.service_quanly_congviec.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository <User, Long> {
    Optional<User> findByUsername(String username);
}
