package com.example.QualifierTask3.entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class QualifierClass {
	
	@Autowired
	@Qualifier("new")
	private Songs song;
	
	public void typeSong() {
		song.type();
	}
}
