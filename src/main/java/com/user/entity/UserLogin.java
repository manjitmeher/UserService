package com.user.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class UserLogin {

	@Id
	private String userId;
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
	
}
