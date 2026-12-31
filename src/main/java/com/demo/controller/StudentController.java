package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.entity.Student;
import com.demo.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
@Autowired
StudentService service;
	@PostMapping("/msg")
	public Student save(@RequestBody Student student) {
		return service.saveStudent(student);
	}
	@GetMapping
	public List<Student> getAll(){
		return service.getStudent();
	}
}

