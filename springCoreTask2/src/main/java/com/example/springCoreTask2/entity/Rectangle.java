package com.example.springCoreTask2.entity;

public class Rectangle implements Shape{
	
	private int length, height;
	
	@Override
	public int area() {
		return length*height;
	}

	public Rectangle() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Rectangle(int length, int height) {
		super();
		this.length = length;
		this.height = height;
	}

	public int getLength() {
		return length;
	}

	public void setLength(int length) {
		this.length = length;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	@Override
	public String toString() {
		return "Rectangle" + length * height +"";
	}
	
	
}
