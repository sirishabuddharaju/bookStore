package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.UserRegister;
import com.example.demo.model.UserDataResponse;
import com.example.demo.model.UserRequestDto;

import java.util.Optional;

import org.springframework.web.multipart.MultipartFile; 


public interface UserRegisterService {
	
	public UserRegister insertUserRegister(UserRequestDto userRegisterDto);
	public UserDataResponse getUserById(Long id);
	public UserRegister checkUserLogin(UserRequestDto userRequestDto);
	List<UserRegister> getAllUsers();
	
    Optional<UserRegister> getUserGraphQlById(Long id);
    
    UserRegister createUser(UserRegister user);
    
    UserRegister updateUser(Long id, UserRegister user);
    
    boolean deleteUser(Long id);

	public UserRegister uploadMultiUserRegister(UserRequestDto userRequestDto, MultipartFile[] files);

	public List<UserRegister> getAllUsersData();
}
