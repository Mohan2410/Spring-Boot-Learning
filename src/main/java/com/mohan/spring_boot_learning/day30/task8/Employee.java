package com.mohan.spring_boot_learning.day30.task8;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Scope("prototype")
@Component("myEmployees")
@PropertySource("classpath:com/mohan/spring_boot_learning/day30/task8/employee.properties")
public class Employee {
	private String employeeId;
	private String employeeName;
	private String employeeDepartment;
	private String salary;
	
	
	public String getEmployeeId() {
		return employeeId;
	}
	@Value("${employeeId}")
	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	
	@Value("${employeeName}")
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public String getEmployeeDepartment() {
		return employeeDepartment;
	}
	@Value("${employeeDepartment}")
	public void setEmployeeDepartment(String employeeDepartment) {
		this.employeeDepartment = employeeDepartment;
	}
	public String getSalary() {
		return salary;
	}
	
	@Value("${salary}")
	public void setSalary(String salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", employeeName=" + employeeName + ", employeeDepartment="
				+ employeeDepartment + ", salary=" + salary + "]";
	}
	
	public void displayEmpDetails() {
		System.out.println("Employee Id: "+employeeId);
		System.out.println("Employee Name: "+employeeName);
		System.out.println("Employee Dept: "+employeeDepartment);
		System.out.println("Salary: "+salary);
	}
	
	
	
	
	
}
