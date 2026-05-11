package com.springboot.usercrud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.springboot.usercrud.entity.UserEntity;
import com.springboot.usercrud.service.UserService;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService userService;

	@GetMapping
	public List<UserEntity> getUsers() {
		return userService.getUsers();
	}

	@PostMapping
	public UserEntity saveUser(@RequestBody UserEntity user) {
		return userService.saveUser(user);
	}
	
	@PutMapping("/{id}")
	public UserEntity updateUser(@PathVariable Long id, @RequestBody UserEntity user) 
	{
		return userService.updateUser(id, user);
	}
	
	@DeleteMapping("/{id}")
	public String deleteUser(@PathVariable Long id) 
	{
	   userService.deleteUser(id);
	   
	   return "User Deleted Successfully";
	}


}
