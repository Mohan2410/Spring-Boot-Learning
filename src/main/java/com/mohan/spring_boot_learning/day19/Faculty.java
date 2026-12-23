package com.mohan.spring_boot_learning.day19;

public class Faculty {
	private int facultyId;
	private String facultyName;
	private String specialization;
	
	public Faculty() {
		super();
	}

	public int getFacultyId() {
		return facultyId;
	}

	public void setFacultyId(int facultyId) {
		this.facultyId = facultyId;
	}

	public String getFacultyName() {
		return facultyName;
	}

	public void setFacultyName(String facultyName) {
		this.facultyName = facultyName;
	}

	public String getSpecialization() {
		return specialization;
	}

	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}

	@Override
	public String toString() {
		return "Faculty [facultyId=" + facultyId + ", facultyName=" + facultyName + ", specialization=" + specialization
				+ "]";
	}
	
	
	
	

}
