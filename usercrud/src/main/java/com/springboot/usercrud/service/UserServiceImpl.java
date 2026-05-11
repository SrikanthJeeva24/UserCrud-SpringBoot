package com.springboot.usercrud.service;

import org.springframework.stereotype.Service;

import com.springboot.usercrud.dto.*;
import com.springboot.usercrud.entity.UserEntity;
import com.springboot.usercrud.repository.UserRepository;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;

	public UserServiceImpl(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public UserResponseDTO createUser(UserRequestDTO dto) {

		UserEntity user = new UserEntity();

		user.setName(dto.getName());
		user.setEmail(dto.getEmail());

		UserEntity savedUser = userRepository.save(user);

		return new UserResponseDTO(savedUser.getId(), savedUser.getName(), savedUser.getEmail());
	}

	@Override
	public List<UserResponseDTO> getAllUsers() {

		List<UserEntity> users = userRepository.findAll();

		return users.stream().map(user -> new UserResponseDTO(user.getId(), user.getName(), user.getEmail())).toList();
	}

	@Override
	public UserResponseDTO updateUser(Long id, UserRequestDTO dto) {

		UserEntity user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User Not Found!"));
		
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		
		UserEntity savedUser = userRepository.save(user);
		
		return new UserResponseDTO(savedUser.getId(), savedUser.getName(), savedUser.getEmail());
	}
	
	@Override
	public UserResponseDTO getUserByid(Long id) {
		
		UserEntity user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User Not Found!"));;
		
		return new UserResponseDTO(user.getId(), user.getName(), user.getEmail());
	}
    
	@Override
	public void deleteUser(Long id) {
		
		UserEntity user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User Not Found!"));;
		
		 userRepository.delete(user);
	}

	
}
