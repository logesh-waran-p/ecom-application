package com.ecommerce.user.service;


import com.ecommerce.user.DTO.AddressDTO;
import com.ecommerce.user.DTO.UserRequest;
import com.ecommerce.user.DTO.UserResponse;
import com.ecommerce.user.models.Address;
import com.ecommerce.user.models.User;
import com.ecommerce.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
	
	private final UserRepository userRepository;

//	private List<User> userList = new ArrayList<>();
//	private Long nextId = 1L;
	
	
	public List<UserResponse> fetchAllUsers(){
		return userRepository.findAll().stream()
				.map(this::mapToUserResponse)
				.collect(Collectors.toList());
	}
	
	
	public void addUser(UserRequest userRequest){
//		user.setId(nextId++);
		User user = new User();
		updateUserFromRequest(user, userRequest);
		userRepository.save(user);
	}
	

	


	public Optional<UserResponse> fetchUser(Long id) {
//		return userList.stream()
//				.filter(user -> user.getId().equals(id))
//				.findFirst();
		return userRepository.findById(id)
				.map(this::mapToUserResponse);
	}
	
	
	public boolean updateUser(Long id, UserRequest updatedUserRequest) {
		return userRepository.findById(id)				
				.map(existingUser -> {
					updateUserFromRequest(existingUser, updatedUserRequest);					
					userRepository.save(existingUser);
					return true;
				}).orElse(false);
	}




	private UserResponse mapToUserResponse(User user) {
		UserResponse response = new UserResponse();
		response.setId(String.valueOf(user.getId()));
		response.setFirstName(user.getFirstName());
		response.setEmail(user.getEmail());
		response.setLastName(user.getLastName());
		response.setPhone(user.getPhone());
		response.setRole(user.getRole());
		
		if(user.getAddress() != null) {
			AddressDTO address = new AddressDTO();
			address.setId(String.valueOf(user.getAddress().getId()));
			address.setStreet(user.getAddress().getStreet());
			address.setCity(user.getAddress().getCity());
			address.setState(user.getAddress().getState());
			address.setCountry(user.getAddress().getCountry());
			address.setZipcode(user.getAddress().getZipcode());
			response.setAddress(address);
		}
		return response;
	}
	
	
	private void updateUserFromRequest(User user, UserRequest userRequest) {
		user.setFirstName(userRequest.getFirstName());
		user.setLastName(userRequest.getLastName());
		user.setEmail(userRequest.getEmail());
		user.setPhone(userRequest.getPhone());
		if(userRequest.getAddress() !=null) {
			Address address = new Address();
			address.setStreet(userRequest.getAddress().getStreet());
			address.setCity(userRequest.getAddress().getCity());
			address.setState(userRequest.getAddress().getState());
			address.setZipcode(userRequest.getAddress().getZipcode());
			address.setState(userRequest.getAddress().getState());
			address.setCountry(userRequest.getAddress().getCountry());
			user.setAddress(address);
		}
	}
	
	
}
