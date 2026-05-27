package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	@Autowired
	private StudentRepository studentRepository;
	
	@GetMapping
	public String getStudents() {
		return studentRepository.getStudents().toString();
	}
	
	
	@GetMapping("/{id}")
	public String getStudent( @PathVariable int id ) {
		return studentRepository.getStudentById(id).toString();
	}
	
	@PostMapping
	public void addStudent(@RequestBody Student s ) {
		 studentRepository.addStudent(s);
	}
	
	
	@DeleteMapping("/{id}")
	public void deleteStudent( @PathVariable int id ) {
	   studentRepository.deleteStudentById(id);
	}
	
}
