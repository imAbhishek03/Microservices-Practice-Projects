package me.in.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import me.in.student.dto.StudentDTO;
import me.in.student.pojo.Student;
import me.in.student.service.StudentService;

@RestController
public class StudentController {
	
	@Autowired
	StudentService service;
	
	@PostMapping("/save-student")
	public ResponseEntity<String> saveStudent(@RequestBody StudentDTO student){
		
		
		
		System.out.println(student.getRoll());
		System.out.println(student.getName());
		System.out.println(student.getStream());
		
		if(service.saveStudent(student)) {
			return ResponseEntity.status(HttpStatus.CREATED).body("Student created successfully");
		} else {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong");
		}
	}
	
	@GetMapping("/get-students")
	public ResponseEntity<List<Student>> getStudent(){
		return null;
	}
}
