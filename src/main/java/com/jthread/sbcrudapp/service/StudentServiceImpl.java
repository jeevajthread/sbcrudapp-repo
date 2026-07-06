package com.jthread.sbcrudapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.jthread.sbcrudapp.entity.Student;
import com.jthread.sbcrudapp.exception.StudentNotFoundException;
import com.jthread.sbcrudapp.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {
	
	@Autowired
	private StudentRepository studentRepository;

	@Override
	public Student saveStudent(Student student) {
		// TODO Auto-generated method stub
		return studentRepository.save(student);
	}

	@Override
	public Student getStudentById(Long id) {
		Optional<Student> optContainer= studentRepository.findById(id);
		if(optContainer.isPresent()) {
			return optContainer.get();
		}
		else {
			throw new StudentNotFoundException("Student not found with id : " +id);
		}
	}

	@Override
	public Student updateStudent(Long id, Student student) {
		Optional<Student> optContainer= studentRepository.findById(id);
		if(optContainer.isPresent()) {
			Student dbStudent = optContainer.get();
			dbStudent.setName(student.getName());
			dbStudent.setAge(student.getAge());
			dbStudent.setEmail(student.getEmail());
			dbStudent.setPhoneNumber(student.getPhoneNumber());
			return studentRepository.save(dbStudent);
		}
		else {
			throw new StudentNotFoundException("Student not found with id : " +id);
		}
	}

	@Override
	public void deleteStudent(Long id) {
		Optional<Student> optContainer= studentRepository.findById(id);
		if(optContainer.isPresent()) {
			studentRepository.deleteById(id);
		}
		else {
			throw new StudentNotFoundException("Student not found with id : " +id);
		}
		
	}

	@Override
	public Student getStudentByEmail(String email) {
		// TODO Auto-generated method stub
		return studentRepository.findByEmail(email);
	}

	@Override
	public List<Student> getStudentsByName(String name) {
		// TODO Auto-generated method stub
		return studentRepository.findByName(name);
	}

	@Override
	public Student getStudentByNameAndAge(String name, Integer age) {
		// TODO Auto-generated method stub
		return studentRepository.findByNameAndAge(name, age);
	}

	@Override
	public int countStudents() {
		// TODO Auto-generated method stub
		return studentRepository.countStudents();
	}
	@Override
	public List<Student> listStudent() {
		Sort sort = Sort.by("name").descending();
		// TODO Auto-generated method stub
		return studentRepository.findAll(sort);
	}

	@Override
	public Page<Student> getStudentsPage(int pageNum, int size) {
		// TODO Auto-generated method stub
		return studentRepository.findAll(PageRequest.of(pageNum, size));
	}

	@Override
	public Page<Student> getStudentsPageSorted(int pageNum, int size,String sortBy, String dir) {
		Sort sort = dir.equalsIgnoreCase("asc")? Sort.by(sortBy).ascending() :
			Sort.by(sortBy).descending();
		return studentRepository.findAll(PageRequest.of(pageNum, size,sort));

	}

}
