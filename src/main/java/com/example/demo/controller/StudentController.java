package com.example.demo.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;

@RestController
@CrossOrigin("*")
public class StudentController {
	
	
	@GetMapping("/jntu/exam/res")
	public Student getStudentDetails(@RequestParam int  rollNo) {
		
		System.out.println("data from react..."+rollNo);
	
		Student stu = new Student(1234,"John","CSE","DRK",78,90,87);
		
		
		
		
		return stu;
	}

}
