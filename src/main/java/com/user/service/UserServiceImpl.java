package com.user.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import com.user.dto.AddressDTO;
import com.user.dto.UserDTO;
import com.user.dto.UserLoginDTO;
import com.user.dto.UserRegisterDTO;
import com.user.entity.Address;
import com.user.entity.User;
import com.user.entity.UserLogin;
import com.user.exception.AddressNotFoundException;
import com.user.exception.UserException;
import com.user.exception.UserLoginException;
import com.user.repository.AddressRepository;
import com.user.repository.UserLoginRepository;
import com.user.repository.UserRepository;

import jakarta.servlet.http.HttpServletRequest;

@Service
@Transactional
public class UserServiceImpl implements UserService, UserDetailsService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private UserLoginRepository userLoginRepository;
	
	@Autowired
	private AddressRepository addressRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private RestTemplate restTemplate;

	@Override
	public String addNewUser(UserRegisterDTO registerDTO) throws UserException {
		Optional<User> optional = userRepository.findById(registerDTO.getUserId());
		if(optional.isPresent()) {
			throw new UserException("User already present with userId: " + registerDTO.getUserId());
		}
		User user = new User();
		user.setUserId((registerDTO.getUserId()).toLowerCase());
		user.setUserName(registerDTO.getUserName());
		user.setMailId(registerDTO.getMailId());
		user.setMobileNumber(registerDTO.getMobileNumber());
		user.setRole("User");
		
		String cartUrl = "http://localhost:3333/cart/createCart?userId=" + registerDTO.getUserId();
		Long cartId = restTemplate.getForObject(cartUrl, Long.class);
		user.setCartId(cartId);
		
		UserLogin userLogin = new UserLogin();
		userLogin.setUserId(registerDTO.getUserId());
		userLogin.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
		userLogin.setLastChanged(LocalDateTime.now());
		userLogin.setRole("User");
		
		
		
		try {
			userRepository.save(user);
			try{
				userLoginRepository.save(userLogin);
			}catch(Exception exc) {
				System.out.printf("exc : "+ exc.getMessage());
				userRepository.deleteById((registerDTO.getUserId()).toLowerCase());
				throw new UserException();
			}
		}catch(Exception ex) {
			System.out.printf("ex : "+ ex.getMessage());
			throw new UserException("Error while adding new user.");
		}
		return "User details added successfully";
	}

	@Override
	public UserDTO getUserDetails(String userId) throws UserException {
		Optional<User> optional = userRepository.findById(userId);
		User user = optional.orElseThrow(()->  new UserException("User details not found"));
		
		UserDTO userDTO = UserDTO.convertEntityToDto(user);
		return userDTO;
	}
	
	@Override
	public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
		Optional<UserLogin> optional = userLoginRepository.findById(userName.toLowerCase());
		UserLogin userLogin = optional.orElseThrow(()-> new UsernameNotFoundException("User is not present, please your credential and  login again."));

		return org.springframework.security.core.userdetails.User
                .withUsername(userLogin.getUserId())
                .password(userLogin.getPassword())
                .authorities(userLogin.getRole())
                .build();
	}

	@Override
	public String chnagePassword(UserLoginDTO userDTO) throws UserLoginException {
		Optional<UserLogin> optional = userLoginRepository.findById(userDTO.getUserId());
		UserLogin userLogin = optional.orElseThrow(()-> new UserLoginException("User details not found."));
		
		userLogin.setPassword(passwordEncoder.encode(userDTO.getPassword()));
		userLogin.setLastChanged(LocalDateTime.now());
		
		userLoginRepository.save(userLogin);
		
		return "Password changed successfully";
	}

	@Override
	public String addNewAddressToUser(String userId, AddressDTO addressDTO) throws UserException {
		Optional<User> optionalUser = userRepository.findById(userId);
		User user = optionalUser.orElseThrow(()-> new UserException("User details not found."));
		Address address = AddressDTO.dtoToEntity(addressDTO);
		List<Address> addressList = user.getAddresses();
		addressList.add(address);
		user.setAddresses(addressList);
		return "Address added succesfully.";
	}

	@Override
	public String removeAddressFromUser(String userId, Long addressId) throws UserException, AddressNotFoundException {
		Optional<User> optionalUser = userRepository.findById(userId);
		User user = optionalUser.orElseThrow(()-> new UserException("User details not found."));
		
		Optional<Address> optionalAddress = addressRepository.findById(addressId);
		Address address = optionalAddress.orElseThrow(()-> new AddressNotFoundException("Address not present."));
		
		user.getAddresses().remove(address);
		return "Address deleted succesfully.";
	}

	@Override
	public AddressDTO getSelectedAddress(Long addressId) throws AddressNotFoundException {
		Optional<Address> optionalAddress = addressRepository.findById(addressId);
		Address address = optionalAddress.orElseThrow(()-> new AddressNotFoundException("Address not present."));
		AddressDTO dto = AddressDTO.entityToDTO(address);
		return dto;
	}

	@Override
	public String getTokenFromRequestHeader(HttpServletRequest request) throws UserLoginException {
		String authHeader = request.getHeader("Authorization");
		if(!authHeader.startsWith("Bearer ")) {
			throw new UserLoginException("User has been logged out, Please login again.");
		}
		return authHeader.substring(7);
	}

	@Override
	public List<AddressDTO> getAllAddress(String userId) throws AddressNotFoundException {
		User user = userRepository.findById(userId).get();
		List<Address> addressList = user.getAddresses();
		List<AddressDTO> dtoList = new ArrayList<>();
		for(Address address: addressList) {
			AddressDTO dto = AddressDTO.entityToDTO(address);
			dtoList.add(dto);
		}
		return dtoList;
	}


}
