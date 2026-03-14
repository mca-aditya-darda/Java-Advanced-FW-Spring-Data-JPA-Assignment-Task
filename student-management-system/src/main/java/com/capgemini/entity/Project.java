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
public class Project implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer projectId;

	private String projectName;

	// MANY TO ONE
	@ManyToOne
	@JoinColumn(name = "student_id")
	private Student student;

	// MANY TO MANY
	@ManyToMany(mappedBy = "projects")
	private List<Student> students;

}