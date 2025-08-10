package com.hexaware.hexanotification.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Notification {
	
	@Id
	private String nid;
	private String notification;
	public Notification() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Notification(String nid, String notification) {
		super();
		this.nid = nid;
		this.notification = notification;
	}
	public String getNid() {
		return nid;
	}
	public void setNid(String nid) {
		this.nid = nid;
	}
	public String getNotification() {
		return notification;
	}
	public void setNotification(String notification) {
		this.notification = notification;
	}
	@Override
	public String toString() {
		return "Notification [nid=" + nid + ", notification=" + notification + "]";
	}
	
}	
