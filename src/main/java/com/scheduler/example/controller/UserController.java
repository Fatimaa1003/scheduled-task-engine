package com.scheduler.example.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.scheduler.example.dto.UserDTO;
import com.scheduler.example.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequiredArgsConstructor
@Slf4j
public class UserController {
	private final UserService userService;
	
	@PostMapping("/createUser")
	public ResponseEntity<UserDTO>createUser(@RequestBody UserDTO user){
		log.info("createUser method from UserController got called");
		return ResponseEntity.ok(userService.createUser(user));
	}

}
