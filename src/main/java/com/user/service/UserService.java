package com.user.service;

import java.util.List;

import com.user.dto.AddressDTO;
import com.user.dto.UserDTO;
import com.user.dto.UserLoginDTO;
import com.user.dto.UserRegisterDTO;
import com.user.exception.AddressNotFoundException;
import com.user.exception.UserException;
import com.user.exception.UserLoginException;

import jakarta.servlet.http.HttpServletRequest;

public interface UserService {

	String addNewUser(UserRegisterDTO registerDTO) throws UserException;
	
	UserDTO getUserDetails(String userId) throws UserException;

	String chnagePassword(UserLoginDTO userDTO) throws UserLoginException;
	
	String addNewAddressToUser(String userId, AddressDTO addressDTO) throws UserException;
	
	String removeAddressFromUser(String userId, Long addressId) throws UserException, AddressNotFoundException;

	AddressDTO getSelectedAddress(Long addressId) throws AddressNotFoundException;

	String getTokenFromRequestHeader(HttpServletRequest request) throws UserLoginException;
	
	List<AddressDTO> getAllAddress(String userId) throws AddressNotFoundException;
}
