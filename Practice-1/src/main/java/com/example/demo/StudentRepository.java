package com.example.demo;

import java.util.*;

import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {
	List<Student> lst = new ArrayList<>(); 
	
	public StudentRepository(){
		
	}
	
	public void addStudent(Student s){
		lst.add(s);
	}
	
	public Student getStudentById(int id) {
		for(Student s : lst) {
			if(s.getId() == id) {
				return s;
			}
		}
		
		return null;
	}
	
	public List<Student> getStudents() {
		
		return lst;
	}
	
	public boolean deleteStudentById(int id) {
		for(Student s : lst) {
			if(s.getId() == id) {
				return lst.remove(s);
			}
		}
		
		return false;
	}
	
}
