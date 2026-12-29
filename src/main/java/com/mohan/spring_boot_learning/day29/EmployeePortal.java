package com.mohan.spring_boot_learning.day29;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("forAllEmployee")
@Scope("prototype")
@PropertySource("classpath:com/mohan/spring_boot_learning/day29/application.properties")class EmployeePortal {
	private String employeeName;
	private String employeeId;
	private int employeeExp;
	private boolean allProjectStatus;
	private long employeeBasicSalary;
	
	public String getEmployeeName() {
		return employeeName;
	}
	@Value("${Employee_name}")
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public String getEmployeeId() {
		return employeeId;
	}
	@Value("${Employee_id}")
	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}
	public int getEmployeeExp() {
		return employeeExp;
	}
	@Value("${Employee_exp}")
	public void setEmployeeExp(int employeeExp) {
		this.employeeExp = employeeExp;
	}
	public boolean isAllProjectStatus() {
		return allProjectStatus;
	}
	@Value("${Employee_projectStatus}")
	public void setAllProjectStatus(boolean allProjectStatus) {
		this.allProjectStatus = allProjectStatus;
	}
	public long getEmployeeBasicSalary() {
		return employeeBasicSalary;
	}
	@Value("${Employee_basicSalary}")
	public void setEmployeeBasicSalary(long employeeBasicSalary) {
		this.employeeBasicSalary = employeeBasicSalary;
	}
	
	public long incrementSalary() {
		if(true) {
			employeeBasicSalary = employeeBasicSalary + 500;
		}
		return employeeBasicSalary;
	}
	@Override
	public String toString() {
		return "EmployeePortal [employeeName=" + employeeName + ", employeeId=" + employeeId + ", employeeExp="
				+ employeeExp + ", allProjectStatus=" + allProjectStatus + ", employeeBasicSalary="
				+ employeeBasicSalary + "]";
	}
	

}
