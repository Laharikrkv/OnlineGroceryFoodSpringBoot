package com.example.user_service.dto.Auth;

import java.util.Set;

import com.example.user_service.entity.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class RegisterRequestDto {

			@NotBlank(message = "Full Name is Required")
			private String fullName;
			
			@Email(message = "Invalid Email Format")
			private String email;
			
			@NotBlank(message = "Password is required")
			private String password;

			@Pattern(regexp = "\\d{10}")
			private String phone;
			
			private Role roles;
}
