package com.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public class UserRegisterDTO {

	@NotEmpty(message = "Please provide userId")
	private String userId;

	@NotEmpty(message = "Please provide user name")
	private String userName;
	
	@NotEmpty(message = "Please provide mobile number")
	private String mobileNumber;

	@Email(message = "Please provide valid email address")
	@NotEmpty(message = "Please provide email address")
	private String mailId;

	@NotEmpty(message = "Please provide password")
	private String password;
	
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getMailId() {
		return mailId;
	}
	public void setMailId(String mailId) {
		this.mailId = mailId;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
}
