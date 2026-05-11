package com.springboot.usercrud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.springboot.usercrud.dto.UserRequestDTO;
import com.springboot.usercrud.dto.UserResponseDTO;
import com.springboot.usercrud.service.UserService;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService userService;

	@GetMapping
	public ResponseEntity<List<UserResponseDTO>> getUsers() {
		return ResponseEntity.ok(userService.getAllUsers());
	}

	@GetMapping("/{id}") 
	public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
	  return ResponseEntity.ok(userService.getUserByid(id));	
	}
	
	@PostMapping
	public ResponseEntity<UserResponseDTO> saveUser(@RequestBody UserRequestDTO user) {
		
		UserResponseDTO response = userService.createUser(user);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<UserResponseDTO> updateUser(@PathVariable Long id, @RequestBody UserRequestDTO user) 
	{
		return ResponseEntity.ok(userService.updateUser(id, user));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteUser(
	        @PathVariable Long id) {

	    userService.deleteUser(id);

	    return ResponseEntity.noContent().build();
	}


}
