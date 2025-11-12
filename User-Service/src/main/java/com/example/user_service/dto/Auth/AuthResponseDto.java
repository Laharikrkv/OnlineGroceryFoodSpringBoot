package com.example.user_service.dto.Auth;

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
public class AuthResponseDto {
			
			private String accessToken;
			private String refreshToken;
			private String tokenType;
			private long expiresIn;
			
}
