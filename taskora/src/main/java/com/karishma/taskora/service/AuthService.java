package com.karishma.taskora.service;

import com.karishma.taskora.model.dto.SignupDTO;
import com.karishma.taskora.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    public SignupResponse registerUser(SignupDTO request)
    {
        if (userRepository.findByEmail(request.getEmail()).isPresent())        {
            throw new EmailAlreadyExists("Email already exists");
        }
    }
}
