package com.hexaware.org.springcoredemo.entity;

public class Emp {
	private int eno;
	private String ename;
	private float sal;
	
	public Emp() {
		super();
		System.out.println("Non-parameterized constructor");

	}
	
	public Emp(int eno, String ename, float sal) {
		super();
		this.eno = eno;
		this.ename = ename;
		this.sal = sal;
		
		System.out.println("Parameterized constructor");

	}
	
	public int getEno() {
		return eno;
	}
	public void setEno(int eno) {
		this.eno = eno;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public float getSal() {
		return sal;
	}
	public void setSal(float sal) {
		this.sal = sal;
	}
	
	@Override
	public String toString() {
		return "Emp [eno=" + eno + ", ename=" + ename + ", sal=" + sal + "]";
	}
	

	

}
