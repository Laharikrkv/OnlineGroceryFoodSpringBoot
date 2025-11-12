package com.example.user_service.dto;

import java.time.LocalDateTime;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {
	
		private Long Id;
		private String email;
		private String fullName;
		private String phone;
		private Set<String> roles;
		private boolean verified;
		private LocalDateTime createdAt;
		private LocalDateTime updatedAt;
}
