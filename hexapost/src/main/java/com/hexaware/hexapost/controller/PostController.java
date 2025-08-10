package com.hexaware.hexapost.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.hexapost.model.Post;

@RestController
@RequestMapping("/post")
public class PostController {
	@GetMapping("/{pid}")
	public Post getPost(@PathVariable String pid) {
		return new Post(pid,"this is post description of "+pid);
	}
}
