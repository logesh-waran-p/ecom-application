package com.app.ecom.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.app.ecom.dto.UserRequest;
import com.app.ecom.dto.UserResponse;
import com.app.ecom.service.UserService;
import lombok.RequiredArgsConstructor;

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
