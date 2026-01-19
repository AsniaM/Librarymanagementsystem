package com.example.library.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.library.modal.UserModal;
import com.example.library.repository.UserRepository;


@Service
public class UserService {
	
	public UserRepository userRepository;
	public UserService ( UserRepository userRepository) {
		this.userRepository=userRepository;
		
	}
	
	public UserModal adduser(UserModal use) {
		return userRepository.save(use);
		
	}
	
public List<UserModal> getall() {
		
		return userRepository.findAll();
		
	}
	
public UserModal getUserById(Long id) {
	
    return userRepository.findById(id).orElse(null);
}

public UserModal updateUser(Long id,UserModal  newUser) {
	
	          UserModal newuser=userRepository.findById(id)
	          .orElseThrow(()->new RuntimeException("User not found"));
	          newuser.setTitle(newUser.getTitle());
	          newuser.setAuthor(newUser.getAuthor());
	          newuser.setYearpublished(newUser.getYearpublished());
	          newuser.setCategory(newUser.getCategory());
	          newuser.setCopiesavailable(newUser.getCopiesavailable());
	          
	          return userRepository.save(newuser);
	          
}
	
	public void deleteUser(Long id){
		userRepository.deleteById(id);
		
	}
	

}
