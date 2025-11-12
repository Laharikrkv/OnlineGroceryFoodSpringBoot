package com.example.user_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.user_service.entity.RefreshToken;
import com.example.user_service.entity.User;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long>{
	
	
					Optional<RefreshToken> findByToken(String Token);
					
					Optional<RefreshToken> findByUser(User user);
					
					void deleteByUser(User user);
					
					void deleteAllByUser(User user);

}
