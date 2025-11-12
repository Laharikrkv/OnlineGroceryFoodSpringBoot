package com.example.user_service.dto.Auth;

import com.example.user_service.dto.UserDTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponseDto {
	
			private UserDTO user;
			private String accessToken;
			private String refreshToken;
			private String tokenType;
			private long expiresIn;
}
