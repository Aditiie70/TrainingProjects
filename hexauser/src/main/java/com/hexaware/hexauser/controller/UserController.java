package com.hexaware.hexauser.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.hexaware.hexauser.model.HexaUser;
import com.hexaware.hexauser.model.Notification;
import com.hexaware.hexauser.model.Post;
@RestController
@RequestMapping("/user")
public class UserController {
	
	    @Autowired
		RestTemplate restTemplate;
	
		@GetMapping("/{uid}")
		public HexaUser getUser(@PathVariable String uid) {
			HexaUser user=new HexaUser(uid," Madhu Sudhan "+uid);
			Notification notification=restTemplate.getForObject("http://localhost:8082/notification/1",Notification.class);
			Post post=restTemplate.getForObject("http://localhost:8081/post/1", Post.class);
			user.setNotification(notification);
			user.setPost(post);
			return user;
		}
}
