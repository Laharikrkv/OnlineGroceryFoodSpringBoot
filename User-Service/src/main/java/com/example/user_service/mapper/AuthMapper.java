package com.example.user_service.mapper;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.user_service.dto.Auth.RegisterRequestDto;
import com.example.user_service.entity.Role;
import com.example.user_service.entity.User;

@Component
public class AuthMapper {

    /**
     * Maps RegisterRequestDTO -> User entity
     */
    public User toUser(RegisterRequestDto dto, PasswordEncoder passwordEncoder) {
        if (dto == null) {
            return null;
        }

        return User.builder()
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .fullName(dto.getFullName())
                .phone(dto.getPhone())
                .role(Role.CUSTOMER)
                .build();
    }
    
}
