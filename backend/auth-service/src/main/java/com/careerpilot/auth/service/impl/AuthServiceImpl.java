package com.careerpilot.auth.service.impl;

import com.careerpilot.auth.dto.requestDto.RegisterRequest;
import com.careerpilot.auth.dto.responseDto.RegisterResponse;
import com.careerpilot.auth.entity.User;
import com.careerpilot.auth.exception.UserAlreadyExistsException;
import com.careerpilot.auth.repository.UserRepository;
import com.careerpilot.auth.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    public RegisterResponse register(RegisterRequest request) {
        Optional<User> existingUser=userRepository.findByEmail(request.email());
        if(existingUser.isPresent()){
            throw new UserAlreadyExistsException(request.email());
        }
        String encodedPassword =
                passwordEncoder.encode(request.password());
        User user = User.register(
                request.email(),
                encodedPassword
        );

        User savedUser = userRepository.save(user);


        return new RegisterResponse(
                savedUser.getId(),
                savedUser.getEmail(),
                "Registration successful ");
    }
}
