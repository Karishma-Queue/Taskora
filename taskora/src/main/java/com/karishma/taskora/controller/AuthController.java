package com.karishma.taskora.controller;

import com.karishma.taskora.model.dto.SignupDTO;
import com.karishma.taskora.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authservice;
    @PostMapping("/signup")
    public SignUpResponse registerUser(@RequestBody SignupDTO req)
    {
        return authservice.registerUser(req);
    }

}
