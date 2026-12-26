package com.mohan.spring_boot_learning.day24;

public class Department {
	private int departmentId;
	private String departName;
	
	public Department() {
		super();
	}

	
	public Department(int departmentId, String departName) {
		super();
		this.departmentId = departmentId;
		this.departName = departName;
	}


	public int getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(int departmentId) {
		this.departmentId = departmentId;
	}

	public String getDepartName() {
		return departName;
	}

	public void setDepartName(String departName) {
		this.departName = departName;
	}
	


	@Override
	public String toString() {
		return "Department [departmentId=" + departmentId + ", departName=" + departName + "]";
	}
	
}
