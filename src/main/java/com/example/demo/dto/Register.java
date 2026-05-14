package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class Register {


	    @NotBlank
	    private String username;

	    @NotBlank
	    private String password;

	    @NotBlank
	    private String email;

		public String getUsername() {
			return username;
		}

		public void setUsername(String username) {
			this.username = username;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		@Override
		public String toString() {
			return "Register [username=" + username + ", email=" + email + "]";
		}

		public Register(@NotBlank String username, @NotBlank String password, @NotBlank String email) {
			super();
			this.username = username;
			this.password = password;
			this.email = email;
		}

		public Register() {
			super();
			// TODO Auto-generated constructor stub
		}
	
	    
}
