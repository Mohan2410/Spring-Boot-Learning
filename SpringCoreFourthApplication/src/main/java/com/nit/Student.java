package com.nit;

public class Student {
	
	String name;
	int id;
	String address;
	Resume resume;
	
	public Student() {
		System.out.println("Student class constructor called");
	}

	public Student(String name, int id, String address, Resume resume) {
		super();
		System.out.println("Parameterized Student constructor called");
		this.name = name;
		this.id = id;
		this.address = address;
		this.resume = resume;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		System.out.println("Name setter called");
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		System.out.println("Id setter called");
		this.id = id;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		System.out.println("Address setter called");
		this.address = address;
	}

	public Resume getResume() {
		return resume;
	}

	public void setResume(Resume resume) {
		System.out.println("Resume setter called");
		this.resume = resume;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", id=" + id + ", address=" + address + ", resume=" + resume + "]";
	}
	
	
	
	  
}
