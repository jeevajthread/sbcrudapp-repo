package com.jthread.sbcrudapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.jthread.sbcrudapp.entity.Student;
import com.jthread.sbcrudapp.service.StudentService;

import jakarta.validation.Valid;

@RestController
//@RequestMapping("/sc")
public class StudentController {
	
	@Autowired
	private StudentService studentService;


	@PostMapping
	public ResponseEntity<Student> saveStudent(@Valid @RequestBody Student student) {
		 
		return new ResponseEntity<Student>(studentService.saveStudent(student),HttpStatus.CREATED);
	}
	@GetMapping
	public List<Student> listStudent(){
	
		return studentService.listStudent();
	}
	@GetMapping("/{stid}")
	public Student getStudentById(@PathVariable("stid") Long id) {
		return studentService.getStudentById(id);
	}
	@PutMapping("/{stid}")
	public Student updateStudent(@PathVariable("stid") Long id,
			 @RequestBody Student student) {
		return studentService.updateStudent(id, student);
	}
	@DeleteMapping("/{stid}")
	public String deleteStudent(@PathVariable("stid") Long id) {
		 studentService.deleteStudent(id);
		 return "Deleted Successfully";
	}
	@GetMapping("/getStudentByEmail")
	public Student getStudentByEmail(@RequestParam("email") String email) {
		return studentService.getStudentByEmail(email);
	}
	
	@GetMapping("/getStudentsByName")
	public List<Student> getStudentsByName(@RequestParam("name") String name){
		return studentService.getStudentsByName(name);
	}
	@GetMapping("/getStudentByNameAndAge")
	public Student getStudentByNameAndAge(@RequestParam("name") String name,
			
			@RequestParam("age") Integer age) {
		return studentService.getStudentByNameAndAge(name, age);
	}
	
	@GetMapping("/countStudents")
	public int countStudents() {
		return studentService.countStudents();
	}
	
	@GetMapping("/getStudentsPage/{pageNum}/{size}")
	public Page<Student> getStudentsPage(
			@PathVariable("pageNum") int pageNum,@PathVariable("size") int size) {
		return studentService.getStudentsPage(pageNum, size);
	}
	@GetMapping("/getStudentsPageSorted")
	public Page<Student> getStudentsPageSorted(
			@RequestParam(name = "pageNum", defaultValue ="0") int pageNum,
			@RequestParam(name = "size", defaultValue ="10") int size,
			@RequestParam(name = "sortBy", defaultValue ="name") String sortBy, 
			@RequestParam(name = "dir", defaultValue ="asc") String dir){
		return studentService.getStudentsPageSorted(pageNum, size, sortBy, dir);
	}
}
