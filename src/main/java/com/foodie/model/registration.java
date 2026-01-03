package com.foodie.model;

public class registration {
	private int userid;
	private String username;
	private String email;
	private String password;
	private String phonenumber;
	private String address;
	private String role;
	
	
	public registration() {
	}


	public registration (String username, String email, String password, String phonenumber, String address,
			String role) {
		super();
		
		this.username = username;
		this.email = email;
		this.password = password;
		this.phonenumber = phonenumber;
		this.address = address;
		this.role = role;
	}


	public int getUserid() {
		return userid;
	}


	public void setUserid(int userid) {
		this.userid = userid;
	}


	public String getUsername() {
		return username;
	}


	public void setUsername(String username) {
		this.username = username;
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


	public String getPhonenumber() {
		return phonenumber;
	}


	public void setPhonenumber(String phonenumber) {
		this.phonenumber = phonenumber;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public String getRole() {
		return role;
	}


	public void setRole(String role) {
		this.role = role;
	}


	@Override
	public String toString() {
		return "registration [userid=" + userid + ", username=" + username + ", email=" + email + ", password="
				+ password + ", phonenumber=" + phonenumber + ", address=" + address + ", role=" + role + "]";
	}
	
	

}
