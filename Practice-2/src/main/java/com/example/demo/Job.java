package com.example.demo;

import java.util.*;

import jakarta.persistence.*;

@Entity
public class Job {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String companyName;
	private String role;
	private double packageAmount;
	private String Location;
	
    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL)
    private List<Application> applications;

	public Job(int id, String companyName, String role, double packageAmount, String location,
			List<Application> applications) {
		super();
		this.id = id;
		this.companyName = companyName;
		this.role = role;
		this.packageAmount = packageAmount;
		Location = location;
		this.applications = applications;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public double getPackageAmount() {
		return packageAmount;
	}

	public void setPackageAmount(double packageAmount) {
		this.packageAmount = packageAmount;
	}

	public String getLocation() {
		return Location;
	}

	public void setLocation(String location) {
		Location = location;
	}

	public List<Application> getApplications() {
		return applications;
	}

	public void setApplications(List<Application> applications) {
		this.applications = applications;
	}

	@Override
	public String toString() {
		return "Job [id=" + id + ", companyName=" + companyName + ", role=" + role + ", packageAmount=" + packageAmount
				+ ", Location=" + Location + ", applications=" + applications + "]";
	}
	
	
	
	
	
}
