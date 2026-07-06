package com.jthread.sbcrudapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.jthread.sbcrudapp.entity.Student;

public interface StudentService {

	public Student saveStudent(Student student);
	
	public Student getStudentById(Long id);
	public Student updateStudent(Long id,Student student);
	public void deleteStudent(Long id);
	
	public Student getStudentByEmail(String email);
	public List<Student> getStudentsByName(String name);
	public Student getStudentByNameAndAge(String name,Integer age);
	public int  countStudents();
	
	public List<Student> listStudent();
	public Page<Student> getStudentsPage(int pageNum, int size);
	
	public Page<Student> getStudentsPageSorted(int pageNum, int size,String sortBy, String dir);
	
	
	
}
