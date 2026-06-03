package com.agrotrack.authservice.dto;

import java.util.Set;

import com.agrotrack.authservice.entity.Varient;

import lombok.Data;

@Data
public class RegisterRequest {

	private String firstname;
	
	private String lastname;

	private String email;
	
	private Long mobilenumber;
	
	private String password;
	
	private Set<Varient> choosevariant;

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Long getMobilenumber() {
		return mobilenumber;
	}

	public void setMobilenumber(Long mobilenumber) {
		this.mobilenumber = mobilenumber;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Set<Varient> getChoosevariant() {
		return choosevariant;
	}

	public void setChoosevariant(Set<Varient> choosevariant) {
		this.choosevariant = choosevariant;
	}
	
	
}
