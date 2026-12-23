package com.mohan.spring_boot_learning.day18;

public class Course {
	private String name = "Spring Framework by Mohan";

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Course [name=" + name + "]";
	}
	
	

}
