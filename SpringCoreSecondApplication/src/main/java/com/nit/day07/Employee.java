package com.nit.day07;

public class Employee {
	int Id;
	String ename;
	String emp_dept;
	
	
	public Employee() {
		super();
	}
	
	public String getEmp_dept() {
		return emp_dept;
	}

	public void setEmp_dept(String emp_dept) {
		this.emp_dept = emp_dept;
	}

	public Employee(int id, String ename,String dept) {
		this.Id = id;
		this.ename = ename;
		this.emp_dept = dept;
	}
	
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}

	@Override
	public String toString() {
		return "Employee [Id=" + Id + ", ename=" + ename + ", emp_dept=" + emp_dept + "]";
	}


}
