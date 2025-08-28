package com.training.ducat.dao;

import java.util.List;

import com.training.ducat.model.Student;

public interface StudentDao {
	
	int addStudent(Student student);
	boolean updateSudent(int ducatId,Student student);
	boolean deleteStudentById(int ducatId);
	List<Student> getAllStudents();
	Student getStudentById(int ducatId);
	Student getStudentByEmail(String email);
	String[] getAllColumns();
	void checkVersion();
	boolean validateEmail(String email);
}
