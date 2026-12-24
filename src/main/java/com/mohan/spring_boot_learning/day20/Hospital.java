package com.mohan.spring_boot_learning.day20;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Hospital {
	private String hospitalName;
	private List<String> departments;
	private Set<String> facilities;
	private Map<String, Doctor> doctorDetails;
	
	public Hospital() {
		super();
	}

	public String getHospitalName() {
		return hospitalName;
	}

	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
	}

	public List<String> getDepartments() {
		return departments;
	}

	public void setDepartments(List<String> departments) {
		this.departments = departments;
	}

	public Set<String> getFacilities() {
		return facilities;
	}

	public void setFacilities(Set<String> facilities) {
		this.facilities = facilities;
	}

	public Map<String, Doctor> getDoctorDetails() {
		return doctorDetails;
	}

	public void setDoctorDetails(Map<String, Doctor> doctorDetails) {
		this.doctorDetails = doctorDetails;
	}

	@Override
	public String toString() {
		return "Hospital [hospitalName=" + hospitalName + ", departments=" + departments + ", facilities=" + facilities
				+ ", doctorDetails=" + doctorDetails + "]";
	}

	
	
	
	
	
}
