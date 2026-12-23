package com.mohan.spring_boot_learning.day19;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class College {
	private String collegeName;
	private List<String> studentNames;
	private Set<String> courses;
	private Map<String, Faculty> facultyDetails;
	
	private Faculty faculty;
	
	public College() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getCollegeName() {
		return collegeName;
	}

	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}

	public List<String> getStudentNames() {
		return studentNames;
	}

	public void setStudentNames(List<String> studentNames) {
		this.studentNames = studentNames;
	}

	public Set<String> getCourses() {
		return courses;
	}

	public void setCourses(Set<String> courses) {
		this.courses = courses;
	}

	public Map<String, Faculty> getFacultyDetails() {
		return facultyDetails;
	}

	public void setFacultyDetails(Map<String, Faculty> facultyDetails) {
		this.facultyDetails = facultyDetails;
	}

	public Faculty getFaculty() {
		return faculty;
	}

	public void setFaculty(Faculty faculty) {
		this.faculty = faculty;
	}

	@Override
	public String toString() {
		return "College [collegeName=" + collegeName + ", studentNames=" + studentNames + ", courses=" + courses
				+ ", facultyDetails=" + facultyDetails + ", faculty=" + faculty + "]";
	}


	
	
	
	
	
}
