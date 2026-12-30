package com.smartcivic.auth.dto;

import com.smartcivic.auth.entity.Role;

public class RegisterResponse {
    private Long userId;
    
   
    private String fullName;

    private String email;

    private Role role;

    private String message;

	public Long getUserId() {
		return userId;
	}

	public String getFullName() {
		return fullName;
	}

	public String getEmail() {
		return email;
	}

	public Role getRole() {
		return role;
	}

	public String getMessage() {
		return message;
	}
}
