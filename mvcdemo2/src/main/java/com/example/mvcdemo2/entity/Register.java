package com.example.mvcdemo2.entity;

public class Register {
	
	private String email;
	private String password;
	private String fullname;
	private String phone;
	private String address;
	private String gender;
	
	
	public Register() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	public Register(String email, String password, String fullname, String phone, String address, String gender) {
		super();
		this.email = email;
		this.password = password;
		this.fullname = fullname;
		this.phone = phone;
		this.address = address;
		this.gender = gender;
	}



	@Override
	public String toString() {
		return "Register [email=" + email + ", password=" + password + ", fullname=" + fullname + ", phone=" + phone
				+ ", address=" + address + ", gender=" + gender + "]";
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
	public String getFullname() {
		return fullname;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}

	

	
}
