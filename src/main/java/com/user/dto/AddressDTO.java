package com.user.dto;

import com.user.entity.Address;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class AddressDTO {

	private Long addressId;
	@NotNull(message = "Please provide pincode")
	private Long pincode;
	@NotEmpty(message = "Please provide city")
	private String city;
	@NotEmpty(message = "Please provide streetNumber")
	private String streetNumber;

	public Long getAddressId() {
		return addressId;
	}
	public void setAddressId(Long addressId) {
		this.addressId = addressId;
	}
	public Long getPincode() {
		return pincode;
	}
	public void setPincode(Long pincode) {
		this.pincode = pincode;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getStreetNumber() {
		return streetNumber;
	}
	public void setStreetNumber(String streetNumber) {
		this.streetNumber = streetNumber;
	}
	
	public static Address dtoToEntity(AddressDTO dto) {
		Address entity = new Address();
		entity.setPincode(dto.getPincode());
		entity.setCity(dto.getCity());
		entity.setStreetNumber(dto.getStreetNumber());
		
		return entity;
	}
	
	public static AddressDTO entityToDTO(Address entity) {
		AddressDTO dto = new AddressDTO();
		dto.setAddressId(entity.getAddressId());
		dto.setPincode(entity.getPincode());
		dto.setCity(entity.getCity());
		dto.setStreetNumber(entity.getStreetNumber());
		
		return dto;
	}
}
