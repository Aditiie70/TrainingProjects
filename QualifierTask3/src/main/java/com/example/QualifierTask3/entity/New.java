package com.example.QualifierTask3.entity;

import org.springframework.stereotype.Component;

@Component("new")
public class New implements Songs{

	@Override
	public void type() {
		System.out.println("New Songs");
	}

}
