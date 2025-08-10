package com.hexaware.hexapost.model;
public class Post {
	private String pid;
	private String description;
	public Post() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Post(String pid, String description) {
		super();
		this.pid = pid;
		this.description = description;
	}
	public String getPid() {
		return pid;
	}
	public void setPid(String pid) {
		this.pid = pid;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
}
