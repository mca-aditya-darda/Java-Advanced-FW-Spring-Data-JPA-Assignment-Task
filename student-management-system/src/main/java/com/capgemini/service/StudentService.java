package com.capgemini.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.entity.Project;
import com.capgemini.entity.Student;
import com.capgemini.repository.ProjectRepository;
import com.capgemini.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private ProjectRepository projectRepository;

	// =========================
	// CREATE
	// =========================

	public void saveStudent(Student student) {
		studentRepository.save(student);
		System.out.println("Student saved successfully");
	}

	public void saveStudents(List<Student> students) {
		studentRepository.saveAll(students);
		System.out.println("Students saved successfully");
	}

	// =========================
	// READ
	// =========================

	public void getStudent(Integer id) {

		Optional<Student> optional = studentRepository.findById(id);

		if (optional.isPresent()) {

			Student student = optional.get();

			System.out.println("Student Found:");
			System.out.println("ID: " + student.getId());
			System.out.println("Name: " + student.getName());
			System.out.println("Mail: " + student.getMailId());
			System.out.println("Contact: " + student.getContactNumber());

		} else {
			System.out.println("Student not found");
		}

	}

	public void getStudents() {

		List<Student> students = studentRepository.findAll();

		for (Student student : students) {

			System.out.println("------------------------");
			System.out.println("ID: " + student.getId());
			System.out.println("Name: " + student.getName());
			System.out.println("Mail: " + student.getMailId());
			System.out.println("Contact: " + student.getContactNumber());

		}

		System.out.println("Students fetched successfully");
	}

	// =========================
	// UPDATE
	// =========================

	public void updateStudent(Integer id, String mailId, Long contactNumber) {

		Optional<Student> optional = studentRepository.findById(id);

		if (optional.isPresent()) {

			Student student = optional.get();

			student.setMailId(mailId);
			student.setContactNumber(contactNumber);

			studentRepository.save(student);

			System.out.println("Student updated successfully");

		} else {
			System.out.println("Student not found");
		}

	}

	// =========================
	// DELETE
	// =========================

	public void deleteStudent(Integer id) {

		Optional<Student> optional = studentRepository.findById(id);

		if (optional.isPresent()) {

			studentRepository.delete(optional.get());

			System.out.println("Student deleted successfully");

		} else {
			System.out.println("Student not found");
		}

	}

	public void deleteStudents() {

		studentRepository.deleteAll();

		System.out.println("All students deleted successfully");
	}

	// =========================
	// RELATIONSHIP METHODS
	// =========================

	// One-To-One

	public void saveOneToOne() {

		Project project = new Project();
		project.setProjectName("AI Project");

		Student student = new Student();
		student.setName("Raja");
		student.setMailId("raja@gmail.com");
		student.setContactNumber(9876543210L);
		student.setProject(project);

		studentRepository.save(student);

		System.out.println("OneToOne saved successfully");
	}

	// One-To-Many

	public void saveOneToMany() {

		Student student = new Student();
		student.setName("Rani");
		student.setMailId("rani@gmail.com");
		student.setContactNumber(9876543211L);

		Project p1 = new Project();
		p1.setProjectName("Spring Boot");
		p1.setStudent(student);

		Project p2 = new Project();
		p2.setProjectName("Microservices");
		p2.setStudent(student);

		student.setProjectList(List.of(p1, p2));

		studentRepository.save(student);

		System.out.println("OneToMany saved successfully");
	}

	// Many-To-One

	public void saveManyToOne() {

		Student student = new Student();
		student.setName("Rocky");
		student.setMailId("rocky@gmail.com");
		student.setContactNumber(9876543212L);

		studentRepository.save(student);

		Project p1 = new Project();
		p1.setProjectName("Docker");
		p1.setStudent(student);

		Project p2 = new Project();
		p2.setProjectName("Kubernetes");
		p2.setStudent(student);

		projectRepository.saveAll(List.of(p1, p2));

		System.out.println("ManyToOne saved successfully");
	}

	// Many-To-Many

	public void saveManyToMany() {

		Project p1 = new Project();
		p1.setProjectName("Cloud");

		Project p2 = new Project();
		p2.setProjectName("DevOps");

		Student s1 = new Student();
		s1.setName("Reena");
		s1.setMailId("reena@gmail.com");
		s1.setContactNumber(9876543213L);
		s1.setProjects(List.of(p1, p2));

		Student s2 = new Student();
		s2.setName("Rohit");
		s2.setMailId("rohit@gmail.com");
		s2.setContactNumber(9876543214L);
		s2.setProjects(List.of(p1, p2));

		studentRepository.saveAll(List.of(s1, s2));

		System.out.println("ManyToMany saved successfully");
	}

}