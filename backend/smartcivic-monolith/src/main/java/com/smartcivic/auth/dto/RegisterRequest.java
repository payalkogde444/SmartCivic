package com.smartcivic.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequest {
   
	@NotBlank(message="Full name is required")
	@Size(max=100,message ="Full name is required")
	private String fullName;
	
     @NotBlank(message ="Email is required ")
     @Size(message="Enter a valid email address")
     @Email(message="Enter a valid email address")
	private String email;
     
     @NotBlank(message="Password is required")
     @Size(min=15,message="Password must contain at least 15 characters")
	private String password;
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
}
