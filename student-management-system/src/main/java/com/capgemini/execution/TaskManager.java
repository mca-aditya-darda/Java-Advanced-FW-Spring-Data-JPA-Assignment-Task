package com.capgemini.execution;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.capgemini.entity.Student;
import com.capgemini.service.StudentService;

@Component
public class TaskManager implements CommandLineRunner {

	@Autowired
	private StudentService studentService;

	@Override
	public void run(String... args) throws Exception {

		// CREATE
		Student student = new Student();
		student.setName("Aditya");
		student.setMailId("aditya@gmail.com");
		student.setContactNumber(9876543200L);

		studentService.saveStudent(student);

		// READ
		studentService.getStudent(1);
		studentService.getStudents();

		// UPDATE
		studentService.updateStudent(1, "updated@gmail.com", 9999999999L);

		// DELETE
		studentService.deleteStudent(2);
		studentService.deleteStudents();;

		// RELATIONS
		studentService.saveOneToOne();
		studentService.saveOneToMany();
		studentService.saveManyToOne();
		studentService.saveManyToMany();

	}
}