package com.springboot.usercrud.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.usercrud.entity.UserEntity;
import com.springboot.usercrud.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	 private UserRepository userRepository;
	
	public List<UserEntity> getUsers() 
	{
		return userRepository.findAll();
	}
	
	public UserEntity saveUser(UserEntity user) {
		return userRepository.save(user);
	}
 
	public UserEntity updateUser(Long id, UserEntity updatedUser) {
		
		UserEntity user = userRepository.findById(id).orElse(null);
		
		if(user != null) {
			user.setName(updatedUser.getName());
			user.setEmail(updatedUser.getEmail());
           
			return userRepository.save(user);
		}
		
		return null;
		
	}
	
	public void deleteUser(Long id) {
		userRepository.deleteById(id);
	}
}
