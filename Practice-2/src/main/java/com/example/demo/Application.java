package com.example.demo;

import jakarta.persistence.*;

@Entity
public class Application {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String applicationDate;
	private String status;
	
	
	 @ManyToOne
	 @JoinColumn(name = "job_id")
	 private Job job;


	 public Application(int id, String applicationDate, String status, Job job) {
		super();
		this.id = id;
		this.applicationDate = applicationDate;
		this.status = status;
		this.job = job;
	 }


	 public int getId() {
		 return id;
	 }


	 public void setId(int id) {
		 this.id = id;
	 }


	 public String getApplicationDate() {
		 return applicationDate;
	 }


	 public void setApplicationDate(String applicationDate) {
		 this.applicationDate = applicationDate;
	 }


	 public String getStatus() {
		 return status;
	 }


	 public void setStatus(String status) {
		 this.status = status;
	 }


	 public Job getJob() {
		 return job;
	 }


	 public void setJob(Job job) {
		 this.job = job;
	 }


	 @Override
	 public String toString() {
		return "Application [id=" + id + ", applicationDate=" + applicationDate + ", status=" + status + ", job=" + job
				+ "]";
	 }
	
	
	
}
