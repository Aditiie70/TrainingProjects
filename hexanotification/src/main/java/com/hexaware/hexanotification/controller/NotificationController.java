package com.hexaware.hexanotification.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.hexanotification.model.Notification;
import com.hexaware.hexanotification.repository.NotificationRepository;
@RestController
@RequestMapping("/notification")
public class NotificationController {
	
	@Autowired
	private NotificationRepository notificationRepository;
	
	@GetMapping("/{nid}")
	public Notification getNotification(@PathVariable String nid) {
		return notificationRepository.findById(nid).orElse(null);
	}


	@PostMapping("/add")
	public Notification addNotification(@RequestBody Notification notification) {
		return notificationRepository.save(notification);
	}
}
