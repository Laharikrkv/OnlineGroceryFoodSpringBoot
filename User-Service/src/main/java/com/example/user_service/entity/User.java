package com.example.user_service.entity;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "users")
public class User implements UserDetails {
	
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id;
		
		@Column(nullable=false)
		private String fullName;
		
		@Column(nullable=false, unique=true)
		private String email;
		
		@Column(unique=true)
		private String phone;
		
		@Column(nullable=false)
		@ToString.Exclude
		private String password;
		
		@Enumerated(EnumType.STRING)
		private Role role;
		
		@Builder.Default
		@Column(nullable=false)
		private boolean verified = false;
		
		private String otpCode;
		private LocalDateTime otpExpiry;
		
		@Builder.Default
		private LocalDateTime createdAt = LocalDateTime.now();
		
		@Builder.Default
		private LocalDateTime updatedAt = LocalDateTime.now();
		
		// Implementing userDetails abstract methods
		
		
		   @Override
		    public Collection<? extends GrantedAuthority> getAuthorities() {
		        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
		    }

		    @Override
		    public String getUsername() {
		        return email;
		    }

		    @Override
		    public boolean isAccountNonExpired() {
		        return true;
		    }

		    @Override
		    public boolean isAccountNonLocked() {
		        return true;
		    }

		    @Override
		    public boolean isCredentialsNonExpired() {
		        return true;
		    }

		    @Override
		    public boolean isEnabled() {
		        return true;
		    }
		
		
}
