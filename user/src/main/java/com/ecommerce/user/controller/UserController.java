package com.ecommerce.user.controller;


import com.ecommerce.user.DTO.UserRequest;
import com.ecommerce.user.DTO.UserResponse;
import com.ecommerce.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

	private final UserService userService;
	
	

	@GetMapping()
	public ResponseEntity<List<UserResponse>> getAllUsers(){
		return new ResponseEntity<>(userService.fetchAllUsers(), HttpStatus.OK);
		//return ResponseEntity.ok(userService.fetchAllUsers());
	}
	
	@PostMapping()
	public ResponseEntity<String> createUsers(@RequestBody UserRequest userRequest){
		userService.addUser(userRequest);
		return ResponseEntity.ok("User added successfully");
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<UserResponse> getByUserId(@PathVariable Long id){
		return userService.fetchUser(id)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
		
	}	
	
	@PutMapping("/{id}")
	public ResponseEntity<String> updateUser(@RequestBody UserRequest updateUserRequest, 
											@PathVariable Long id){
		boolean updated = userService.updateUser(id, updateUserRequest);
		if(updated) {
			return ResponseEntity.ok("User updated successfully");
		}
		return ResponseEntity.notFound().build();
	}
	
	
	
	
}
