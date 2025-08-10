package com.hexaware.hexauser.model;
public class HexaUser {
	private String uid;
	private String uname;
	private Post post;
	private Notification notification;
	public HexaUser() {
		super();
		// TODO Auto-generated constructor stub
	}
	public HexaUser(String uid, String uname) {
		super();
		this.uid = uid;
		this.uname = uname;
	}
	public HexaUser(String uid, String uname, Post post) {
		super();
		this.uid = uid;
		this.uname = uname;
		this.post = post;
	}
	public HexaUser(String uid, String uname, Post post, Notification notification) {
		super();
		this.uid = uid;
		this.uname = uname;
		this.post = post;
		this.notification = notification;
	}
	public String getUid() {
		return uid;
	}
	public void setUid(String uid) {
		this.uid = uid;
	}
	public String getUname() {
		return uname;
	}
	public void setUname(String uname) {
		this.uname = uname;
	}
	public Post getPost() {
		return post;
	}
	public void setPost(Post post) {
		this.post = post;
	}
	public Notification getNotification() {
		return notification;
	}
	public void setNotification(Notification notification) {
		this.notification = notification;
	}
	@Override
	public String toString() {
		return "HexaUser [uid=" + uid + ", uname=" + uname + ", post=" + post + ", notification=" + notification + "]";
	}
	
}
