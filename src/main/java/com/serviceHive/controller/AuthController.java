package com.serviceHive.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.serviceHive.dto.LoginDTO;
import com.serviceHive.dto.UserDTO;
import com.serviceHive.entity.User;
import com.serviceHive.service.UserService;
import com.serviceHive.util.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private UserService userService;
	@Autowired
	private JwtUtil jwtUtil;

	@PostMapping("/signup")
	public String register(@RequestBody UserDTO userDTO) {
		User user = userService.registerUser(userDTO);
		return jwtUtil.generateToken(user.getEmail());
	}

	@PostMapping("/login")
	public String login(@RequestBody LoginDTO loginDTO) {
		User user = userService.authenticate(loginDTO.getEmail(), loginDTO.getPassword());
		return "Token :"+jwtUtil.generateToken(user.getEmail());
	}
}
