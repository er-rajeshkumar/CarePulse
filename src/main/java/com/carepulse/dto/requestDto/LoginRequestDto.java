package com.carepulse.dto.requestDto;

import jakarta.validation.constraints.NotBlank;

public class LoginRequestDto {

	@NotBlank(message = "Username is mandatory")
	private String userName;
	
	@NotBlank(message = "Password is mandatory")
	private String password;
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
}
