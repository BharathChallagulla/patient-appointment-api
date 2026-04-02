package com.appointments.patient_appointment.service;

import com.appointments.patient_appointment.dto.request.LoginRequest;
import com.appointments.patient_appointment.dto.request.RegisterRequest;
import com.appointments.patient_appointment.dto.response.AuthResponse;
import com.appointments.patient_appointment.exception.DuplicateResourceException;
import com.appointments.patient_appointment.exception.ResourceNotFoundException;
import com.appointments.patient_appointment.model.UserAccount;
import com.appointments.patient_appointment.repo.UserAccountRepository;
import com.appointments.patient_appointment.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserAccountRepository userAccountRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthResponse register(RegisterRequest request){
        Optional<UserAccount> user  = userAccountRepository.findByUsername(request.username());

        if(user.isPresent()){
            throw new DuplicateResourceException("User already exists with username: " + request.username());
        }

        UserAccount newUser = UserAccount
                .builder()
                .username(request.username())
                .passwordHash(passwordEncoder.encode(request.password()))
                .role(request.role())
                .build();

        userAccountRepository.save(newUser);

        // generate and return token
        String token = jwtService.generateToken(newUser);
        return new AuthResponse(token);
    }

    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(),
                        request.password()
                )
        );

        // credentials valid — load user and generate token
        UserAccount user = userAccountRepository.findByUsername(request.username())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with username: " + request.username()
                ));

        String token = jwtService.generateToken(user);
        return new AuthResponse(token);
    }
}
