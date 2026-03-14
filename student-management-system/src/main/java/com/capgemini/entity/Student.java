package com.capgemini.entity;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	private String name;
	private String mailId;
	private Long contactNumber;

	// ONE TO ONE
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "one_to_one_project_id")
	private Project project;

	// ONE TO MANY
	@OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
	private List<Project> projectList;

	// MANY TO MANY
	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(name = "student_project", joinColumns = @JoinColumn(name = "student_id"), inverseJoinColumns = @JoinColumn(name = "project_id"))
	private List<Project> projects;

}