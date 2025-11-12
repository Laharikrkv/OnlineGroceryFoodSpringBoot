package com.example.user_service.mapper;

import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

import com.example.user_service.dto.UserDTO;
import com.example.user_service.entity.User;


@Mapper(componentModel = "spring")
public interface UserMapper {
	
		UserDTO toDto(User user);
		User toEntity(UserDTO userDto);
}
