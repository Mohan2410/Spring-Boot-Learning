package com.mohan.spring_boot_learning.day25;

import org.springframework.beans.factory.annotation.Autowired;

public class Student {
	private int studentId;
	private String studentName;
	
	@Autowired
	private Address address;
	
	public Student() {
		super();
	}
	
	
	public Student(Address address) {
		super();
		System.out.println("by constructor");
		this.address = address;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		System.out.println("by setter");
		this.address = address;
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", address=" + address + "]";
	}
	
}
