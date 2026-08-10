package com.careerpilot.auth.service.impl;

import com.careerpilot.auth.dto.requestDto.LoginRequest;
import com.careerpilot.auth.dto.requestDto.RefreshTokenRequest;
import com.careerpilot.auth.dto.requestDto.RegisterRequest;
import com.careerpilot.auth.dto.responseDto.LoginResponse;
import com.careerpilot.auth.dto.responseDto.RefreshTokenResponse;
import com.careerpilot.auth.dto.responseDto.RegisterResponse;
import com.careerpilot.auth.entity.RefreshToken;
import com.careerpilot.auth.entity.User;
import com.careerpilot.auth.exception.UserAlreadyExistsException;
import com.careerpilot.auth.jwt.JwtService;
import com.careerpilot.auth.jwt.JwtToken;
import com.careerpilot.auth.repository.UserRepository;
import com.careerpilot.auth.security.CustomUserDetails;
import com.careerpilot.auth.service.AuthService;
import com.careerpilot.auth.service.RefreshTokenService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final RefreshTokenService refreshTokenService;
    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder,AuthenticationManager authenticationManager, JwtService jwtService,RefreshTokenService refreshTokenService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService=jwtService;
        this.refreshTokenService = refreshTokenService;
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

    @Override
    public LoginResponse login(LoginRequest request) {
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.email(),
                                request.password()
                        )
                );

        UserDetails userDetails =
                (UserDetails) authentication.getPrincipal();

        JwtToken jwtToken =
                jwtService.generateAccessToken(userDetails);
        User user = userRepository
                .findByEmail(userDetails.getUsername())
                .orElseThrow();

        RefreshToken refreshToken =
                refreshTokenService.createRefreshToken(user);

        return new LoginResponse(
                jwtToken.accessToken(),
                refreshToken.getToken(),
                "Bearer",
                jwtToken.expiresIn()
        );
    }

    @Override
    public RefreshTokenResponse refreshToken(
            RefreshTokenRequest request) {

        // Step 1
        RefreshToken refreshToken =
                refreshTokenService.verifyRefreshToken(
                        request.refreshToken());

        // Step 2
        User user = refreshToken.getUser();

        // Step 3
        JwtToken jwtToken =
                jwtService.generateAccessToken(
                        new CustomUserDetails(user));

        // Step 4
        return new RefreshTokenResponse(
                jwtToken.accessToken(),
                refreshToken.getToken(),
                "Bearer",
                jwtToken.expiresIn()
        );
    }

}
