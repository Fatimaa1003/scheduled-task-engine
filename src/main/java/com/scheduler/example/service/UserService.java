package com.scheduler.example.service;

import org.springframework.stereotype.Service;

import com.scheduler.example.dto.UserDTO;
import com.scheduler.example.entity.User;
import com.scheduler.example.mapper.UserMapper;
import com.scheduler.example.repo.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
@RequiredArgsConstructor
@Slf4j
@Service
public class UserService {
	private final UserMapper userMapper;
	private final UserRepository userRepository;
 
	public UserDTO createUser(UserDTO userDTO) {
		log.info("createUser method from userService got called");
		User user=userMapper.dtoToEnttity(userDTO);
		User savedUser=userRepository.save(user);
		return userMapper.entityToDto(savedUser);
	}
}
