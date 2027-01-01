package com.mohan.spring_boot_learning.day31.task9_3;

import org.springframework.stereotype.Component;

@Component("student")
public class Student {
	private int studentId;
	private String studentName;
	private int marks1;
	private int marks2;
	private int marks3;
	
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public void setMarks1(int marks1) {
		this.marks1 = marks1;
	}
	public void setMarks2(int marks2) {
		this.marks2 = marks2;
	}
	public void setMarks3(int marks3) {
		this.marks3 = marks3;
	}
	
	public int calculateTotal() {
		int totalMarks = marks1 + marks2 + marks3;
		return totalMarks;
	}
	
	public double calculatePercentage() {
		double percentage = (calculateTotal() / 300.0) * 100;
		return percentage;
	}
	
	public String calculateResult() {
		if(marks1 >= 35 && marks2 >=35 && marks3 >=35) {
			return "Pass";
		}else {
			return "Fail";
		}
	}
	
	public void displayResult() {
		System.out.println("****Student Result Details****");
		System.out.println("Student ID: " + studentId);
		System.out.println("Student Name: " + studentName);
		System.out.println("Subject 1: " + marks1);
		System.out.println("Subject 2: " + marks2);
		System.out.println("Subject 3: " + marks3);
		System.out.println();
		System.out.println("Total Marks: "+calculateTotal());
		System.out.println("Percentage: "+calculatePercentage());
		System.out.println("Result: "+calculateResult());
	}
}
