package com.example.QualifierTask3.entity;

import org.springframework.stereotype.Component;

@Component("old")
public class Old implements Songs {

	@Override
	public void type() {
		System.out.println("Songs of 90's");
		
	}

}
