package com.mohan.spring_boot_learning.day13;

public class Employee {
	private int eId;
	private String eName;
	private String departmentName;
	private long mobileNumber;
	
	private Address address;

	
	
	public Employee() {
		super();
		System.out.println("Employee object is created");
		// TODO Auto-generated constructor stub
	}

	public Employee(int eId, String eName) {
		super();
		System.out.println("Employee parameterized constructor object is created/called");

		this.eId = eId;
		this.eName = eName;
	}
	
	public void seteId(int eId) {
		this.eId = eId;
	}

	

	public void seteName(String eName) {
		this.eName = eName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public void setMobileNumber(long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Employee [eId=" + eId + ", eName=" + eName + "]";
	}
	
	
	
	
}
