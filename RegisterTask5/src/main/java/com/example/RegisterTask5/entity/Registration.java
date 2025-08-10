package com.example.RegisterTask5.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Registration {
	@Id
    private String email;
    private String password;
    private String name;
    private String phoneNo;
    
    
	@Override
	public String toString() {
		return "Registration [email=" + email + ", password=" + password + ", name=" + name + ", phoneNo=" + phoneNo
				+ "]";
	}
	public Registration() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Registration(String email2, String password2, String name2, String phoneNo2) {
		// TODO Auto-generated constructor stub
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
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPhoneNo() {
		return phoneNo;
	}
	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}
    
    

}
