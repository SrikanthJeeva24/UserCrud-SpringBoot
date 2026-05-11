package com.springboot.usercrud.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.usercrud.dto.*;
import com.springboot.usercrud.entity.UserEntity;
import com.springboot.usercrud.repository.UserRepository;

public interface UserService {

	UserResponseDTO createUser(UserRequestDTO dto);
	
	List<UserResponseDTO> getAllUsers();
	
	UserResponseDTO getUserByid(Long id);
	
	UserResponseDTO updateUser(Long id, UserRequestDTO user);
	
	void deleteUser(Long id);
	

}
