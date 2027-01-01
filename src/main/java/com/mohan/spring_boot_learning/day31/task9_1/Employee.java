package com.mohan.spring_boot_learning.day31.task9_1;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("empDetails")
@Scope("prototype")
@PropertySource("classpath:com/mohan/spring_boot_learning/day31/task9_1/employee.properties")
public class Employee {
	private int employeeId;
	private String employeeName;
	private double salary;
	
	public int getEmployeeId() {
		return employeeId;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public double getSalary() {
		return salary;
	}

	@Value("${eid}")
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	@Value("${ename}")
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	@Value("${esal}")
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public void displayEmployeeDetails() {
		System.out.println("Employee Id: "+employeeId);
		System.out.println("Employee Name: "+employeeName);
		System.out.println("Salary: "+salary);
	}
	
	
}
