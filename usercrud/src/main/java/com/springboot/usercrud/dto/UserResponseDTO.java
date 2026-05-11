package com.springboot.usercrud.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDTO {
 
	private Long id;
	
	private String name;
	
   private String email;
}
