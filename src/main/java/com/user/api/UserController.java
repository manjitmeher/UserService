package com.user.api;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.user.dto.AddressDTO;
import com.user.dto.UserDTO;
import com.user.dto.UserLoginDTO;
import com.user.dto.UserRegisterDTO;
import com.user.exception.AddressNotFoundException;
import com.user.exception.UserException;
import com.user.exception.UserLoginException;
import com.user.service.UserService;
import com.user.util.JwtUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	UserService userService;
	
	@Autowired
    private AuthenticationManager authenticationManager;
	
	@Autowired 
	private JwtUtil jwtUtil;
	
	@Autowired
	private HttpServletRequest request;
	
	private ConcurrentHashMap<String, UserDTO> map = new ConcurrentHashMap<>();
	
	@GetMapping("/users/{userId}")
	public ResponseEntity<UserDTO> getUserDetails(@PathVariable("userId") String userId) throws UserException{
		UserDTO response = userService.getUserDetails(userId);
		
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	@PostMapping("/userRegister")
	public ResponseEntity<HashMap<String, String>> addNewUser(@Valid @RequestBody UserRegisterDTO registerDTO) throws UserException{
		String message = userService.addNewUser(registerDTO);
		HashMap<String, String> response = new HashMap<>();
		response.put("message", message);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	@PostMapping("/userLogin")
	public ResponseEntity<HashMap<String, String>> loginUser(@Valid @RequestBody UserLoginDTO loginDto) throws UserLoginException, UserException{
		try {
			Authentication authentication = authenticationManager.authenticate(
		            new UsernamePasswordAuthenticationToken(loginDto.getUserId(), loginDto.getPassword())
		    );
		}catch(Exception ex) {
			System.out.println(ex.getClass().getName() + " : " + ex.getMessage());
			throw new UserLoginException("User login failed.");
		}
		String token = jwtUtil.generateToken(loginDto.getUserId());
		UserDTO userDTO = userService.getUserDetails(loginDto.getUserId());
		map.put(token, userDTO);
		HashMap<String, String> response = new HashMap<String, String>();
		response.put("token", token);
		return new ResponseEntity<HashMap<String, String>>(response, HttpStatus.OK);
	}

	@GetMapping("/logout")
	public ResponseEntity<String> logoutUser() throws UserLoginException {
		String token = userService.getTokenFromRequestHeader(request);
		if(map.get(token) == null) {
			throw new UserLoginException("User has been logged out, Please login again.");
		}
		map.remove(token);
		
		return new ResponseEntity<String>("User logged out", HttpStatus.OK);
	}
	
	@GetMapping("/getUserByToken")
	public ResponseEntity<UserDTO> userDetailsByToken() throws UserLoginException{
		String token = userService.getTokenFromRequestHeader(request);
		if(map.get(token) == null) {
			System.out.println("token not found");
			throw new UserLoginException("User has been logged out, Please login again.");
		}
		UserDTO userDTO = map.get(token);

		return new ResponseEntity<>(userDTO, HttpStatus.OK);
	}
	
	@GetMapping("/changePassword")
	public String changeUserPassword(@RequestParam(value = "newPassword") String newPassword) throws UserLoginException {
		String token = userService.getTokenFromRequestHeader(request);
		if(map.get(token) == null) {
			throw new UserLoginException("User has been logged out, Please login again.");
		}
		UserDTO userDTO = map.get(token);
		UserLoginDTO loginDTO = new UserLoginDTO();
		loginDTO.setUserId(userDTO.getUserId());
		loginDTO.setPassword(newPassword);
		String message = userService.chnagePassword(loginDTO);
		
		return message;
	}

	@PostMapping("/addNewAddress")
	public String addNewAddress(@Valid @RequestBody AddressDTO addressDTO) throws UserLoginException, UserException {
		String token = userService.getTokenFromRequestHeader(request);
		if(map.get(token) == null) {
			throw new UserLoginException("User has been logged out, Please login again.");
		}
		UserDTO userDTO = map.get(token);
		String message = userService.addNewAddressToUser(userDTO.getUserId(), addressDTO);
		
		return message;
	}
	
	@GetMapping("/removeAddress")
	public String removeAddress(@RequestParam(value = "addressId") Long addressId)
			throws UserLoginException, UserException, AddressNotFoundException {
		String token = userService.getTokenFromRequestHeader(request);
		if(map.get(token) == null) {
			throw new UserLoginException("User has been logged out, Please login again.");
		}
		UserDTO userDTO = map.get(token);
		String message = userService.removeAddressFromUser(userDTO.getUserId(), addressId);
		
		return message;
	}
	
	@GetMapping("/getSelectedAddress/{addressId}")
	public ResponseEntity<AddressDTO> getSelectedAddress(@PathVariable("addressId") String addressId) throws UserLoginException, AddressNotFoundException {
		System.out.println("Request reached " + addressId);
		String token = userService.getTokenFromRequestHeader(request);
		if(map.get(token) == null) {
			throw new UserLoginException("User has been logged out, Please login again.");
		}
		AddressDTO addressDTO = userService.getSelectedAddress(Long.parseLong(addressId));
		
		return new ResponseEntity<>(addressDTO, HttpStatus.OK);
	}
	
	@GetMapping("/getAllAddress")
	public ResponseEntity<List<AddressDTO>> getAllAddress() throws UserLoginException, AddressNotFoundException {
		String token = userService.getTokenFromRequestHeader(request);
		if(map.get(token) == null) {
			throw new UserLoginException("User has been logged out, Please login again.");
		}
		UserDTO userDTO = map.get(token);
		List<AddressDTO> addressDTOList = userService.getAllAddress(userDTO.getUserId());
		
		return new ResponseEntity<>(addressDTOList, HttpStatus.OK);
	}
}

