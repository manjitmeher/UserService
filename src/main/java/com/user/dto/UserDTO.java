package com.user.dto;

import java.util.List;

import com.user.entity.User;

public class UserDTO {

	private String userId;
	private String userName;
	private String mailId;
	private String mobileNumber;
	private String role;
	private List<AddressDTO> addresses;
	private Long cartId;
	
	public Long getCartId() {
		return cartId;
	}
	public void setCartId(Long cartId) {
		this.cartId = cartId;
	}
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
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getMailId() {
		return mailId;
	}
	public void setMailId(String mailId) {
		this.mailId = mailId;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public List<AddressDTO> getAddresses() {
		return addresses;
	}
	public void setAddresses(List<AddressDTO> addresses) {
		this.addresses = addresses;
	}
	
	public static UserDTO convertEntityToDto(User user) {
		UserDTO userDTO = new UserDTO();
		userDTO.setUserName(user.getUserName());
		userDTO.setMobileNumber(user.getMobileNumber());
		userDTO.setUserId(user.getUserId());
		userDTO.setMailId(user.getMailId());
		userDTO.setRole(user.getRole());
		userDTO.setCartId(user.getCartId());
		
		return userDTO;
	}
	
	public static User convertDtoToEntity(UserDTO userDTO) {
		User user = new User();
		user.setUserName(userDTO.getUserName());
		user.setMobileNumber(userDTO.getMobileNumber());
		user.setUserId(userDTO.getUserId());
		user.setMailId(userDTO.getMailId());
		user.setRole(userDTO.getRole());
		
		return user;
	}
}
