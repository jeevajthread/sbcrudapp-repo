package com.jthread.sbcrudapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jthread.sbcrudapp.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

	// custom methods

	public Student findByEmail(String email);

	public List<Student> findByName(String name);

	public Student findByNameAndAge(String name, Integer age);

	// Native query , JPQL

	// Find the count of students
	/*
	 * @Query("SELECT COUNT(s) FROM Student s") int countStudents();
	 * 
	 * @Query("SELECT s FROM Student s ORDER BY s.name ASC") List<Student>
	 * findAllStudentsWithCustomSorting();
	 * 
	 * @Query("SELECT e FROM Student e WHERE e.name LIKE:startsWith%") List<Student>
	 * findStudentsWithNameStartingWith(@Param("startsWith") String startsWith);
	 */

	@Query(value = "SELECT COUNT(*) FROM student_details", nativeQuery = true)
	int countStudents();

	@Query(value = "SELECT * FROM student_details ORDER BY name ASC", nativeQuery = true)

	List<Student> findAllStudentsWithCustomSorting();

}
