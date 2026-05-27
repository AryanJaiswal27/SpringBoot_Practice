package com.example.demo;

public class Student {
	private int id;
	private String name;
	private String email;
	private String branch;
	private double cgpa;
	public Student(int id, String name, String email, String branch, double cgpa) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.branch = branch;
		this.cgpa = cgpa;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public double getCgpa() {
		return cgpa;
	}
	public void setCgpa(double cgpa) {
		this.cgpa = cgpa;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", email=" + email + ", branch=" + branch + ", cgpa=" + cgpa
				+ "]";
	}
	
	
}
