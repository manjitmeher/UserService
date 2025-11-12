package com.user.dto;

import java.time.LocalDateTime;

import com.user.entity.UserLogin;

import jakarta.validation.constraints.NotEmpty;

public class UserLoginDTO {
	
	@NotEmpty(message = "Please provide userId")
	private String userId;
	
	@NotEmpty(message = "Please provide password")
	private String password;
	private LocalDateTime lastChanged;
	private String role;
	
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public LocalDateTime getLastChanged() {
		return lastChanged;
	}
	public void setLastChanged(LocalDateTime lastChanged) {
		this.lastChanged = lastChanged;
	}
	
	public static UserLoginDTO convertEntityToDto(UserLogin userLogin) {
		UserLoginDTO loginDTO = new UserLoginDTO();
		loginDTO.setPassword(userLogin.getPassword());
		loginDTO.setUserId(userLogin.getUserId());
		
		return loginDTO;
	}
	
	public static UserLogin convertDtoToEntity(UserLoginDTO loginDTO) {
		UserLogin userLogin = new UserLogin();
		userLogin.setUserId(loginDTO.getUserId());
		userLogin.setPassword(loginDTO.getPassword());
		
		return userLogin;
	}
}
