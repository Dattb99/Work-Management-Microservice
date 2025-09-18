package com.bkacad.thuchanh.service_quanly_congviec.controller;

import com.bkacad.thuchanh.service_quanly_congviec.model.User;
import com.bkacad.thuchanh.service_quanly_congviec.repository.UserRepository;
import com.bkacad.thuchanh.service_quanly_congviec.security.JwtUtil;
import com.bkacad.thuchanh.servicequanlyduan.dto.request.AuthRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
//    private final AuthenticationManager authenticationManager;
//    private final JwtUtil jwtUtil;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {

        try {
            // tìm user trong DB
            User user = userRepository.findByUsername(request.getUsername())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            // kiểm tra password
            if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password");
            }

            // tạo JWT token
            String token = jwtUtil.generateToken(user.getUsername(), user.getRole());

            // chỉ trả về token
            return ResponseEntity.ok(Map.of("token", token));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Login failed: " + e.getMessage());
        }
    }
}

//        String username = request.getUsername();
//        String password = request.getPassword();
//        try {
//            Authentication authentication = authenticationManager.authenticate(
//                    new UsernamePasswordAuthenticationToken(username, password)
//            );
//            String token = jwtUtil.generateToken(username);
//            return ResponseEntity.ok(token);
//        } catch (AuthenticationException e) {
//            return ResponseEntity.status(401).body("Sai username hoặc password");
//        }
//    }

