package com.nit.day07;

public class Student {
	int rollNo;
	String sname;
	String course;
	
	public Student() {
		super();
	}
	public Student(int rollno,String sname,String course) {
		this.rollNo = rollno;
		this.sname = sname;
		this.course = course;
	}
	
	public int getRollNo() {
		return rollNo;
	}
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", sname=" + sname + ", course=" + course + "]";
	}
	public String m1() {
		return "Student [rollNo=" + rollNo + ", sname=" + sname + ", course=" + course + "]";
	}
	
	
	
	
}
