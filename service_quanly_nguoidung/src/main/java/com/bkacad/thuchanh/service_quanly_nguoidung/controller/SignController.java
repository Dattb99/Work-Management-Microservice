package com.bkacad.thuchanh.service_quanly_nguoidung.controller;

import com.bkacad.thuchanh.service_quanly_nguoidung.security.services.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/sign")
public class SignController {
    @Autowired
    private UserServiceImpl userService;

    @GetMapping("/signup")
    public String signup(){
        return "signup";
    }

    @PostMapping("signup-post")
    public String signup(@RequestParam("username") String username,
                         @RequestParam("password") String password) {
        userService.signup(username, password);
        return "redirect:login";
    }
}
