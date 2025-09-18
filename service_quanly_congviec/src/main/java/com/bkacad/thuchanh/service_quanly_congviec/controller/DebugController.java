package com.bkacad.thuchanh.service_quanly_congviec.controller;

import com.bkacad.thuchanh.service_quanly_congviec.client.UserServiceClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/debug")
@RequiredArgsConstructor
public class DebugController {
    private final UserServiceClient userClient;

    @GetMapping("/user/{id}")
    public ResponseEntity<?> hit(@PathVariable Long id) {

        return ResponseEntity.ok(userClient.getUserById(id));
    }
}

