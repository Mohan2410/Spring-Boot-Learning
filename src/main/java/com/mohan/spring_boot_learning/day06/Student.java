package com.mohan.spring_boot_learning.day06;

public class Student {
	private String sname;
	private int rollNumber;
	
	private int math_Marks;
	private int science_Marks;
	private int english_Marks;
	private int PHE_Marks;
	private int nativLang_Marks;
	
	private int total_marks;
	private double average_of_marks;
	
	private String result;
	private String grade;
	
	private Address address;

	public Student(String sname, int rollNumber, int math_Marks, int science_Marks, int english_Marks, int pHE_Marks,
			int nativLang_Marks, Address address) {
		super();
		this.sname = sname;
		this.rollNumber = rollNumber;
		this.math_Marks = math_Marks;
		this.science_Marks = science_Marks;
		this.english_Marks = english_Marks;
		this.PHE_Marks = pHE_Marks;
		this.nativLang_Marks = nativLang_Marks;
		this.address = address;
		
		total_marks = findTotal();
		average_of_marks = findAverage();
		result = findResult();
		grade = findGrade();
	}
	
	public int findTotal() {
		return math_Marks + 
				science_Marks + 
				english_Marks + 
				PHE_Marks + 
				nativLang_Marks;
	}
	
	public double findAverage() {
		return total_marks / 5.0;
	}
	
	public String findResult() {
		if(math_Marks<35 || science_Marks<35 || english_Marks<35 || PHE_Marks<35 || nativLang_Marks<35) {
			return "Fail";
		}else {
			return "Pass";
		}
	}
	
	public String findGrade() {
		if(result.equals("Fail")) {
			return "No Grade";
		}else if(average_of_marks >= 90) {
			return "A+";
		}else if(average_of_marks >= 70) {
			return "A";
		}else if(average_of_marks >= 60) {
			return "B";
		}else {
			return "C";		
		}
	}

	@Override
	public String toString() {
		return "\n-------------Student Result----------------\n"
				+ "Student Name: "+sname +"\n"
				+ "Student Roll Number: "+rollNumber+"\n"
				+ "------------------------------------------\n"
				+ "------------Student Marks-----------------\n"
				+ "Maths Marks: "+math_Marks+"\n"
				+ "Science Marks: "+science_Marks+"\n"
				+ "English Marks: "+english_Marks+"\n"
				+ "Physics Marks: "+PHE_Marks+"\n"
				+ "Native Language: "+nativLang_Marks+"\n"
				+ "------------------------------------------\n"
				+ "Total marks: "+total_marks+"\n"
				+ "Average marks: "+average_of_marks+"\n"
				+ "Result(Pass/Fail): "+result+"\n"
				+ "Grade: "+grade+"\n"
				+ "------------------------------------------\n"
				+ "Address: "+address+"\n"
				+ "--------------------------------------------";
	}
	
	

	
	
	

}
