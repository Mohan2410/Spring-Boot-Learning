package com.mohan.spring_boot_learning.day28;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
@Component("forAllEmployeeSetter")
@Scope("prototype")
public class EmployeePortal {
	private String employeeName;
	private String employeeId;
	private int employeeExp;
	private boolean allProjectStatus;
	private long employeeBasicSalary;
	public String getEmployeeName() {
		return employeeName;
	}
	
	@Value("Mohan")
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public String getEmployeeId() {
		return employeeId;
	}
	
	@Value("20CM035")
	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}
	public int getEmployeeExp() {
		return employeeExp;
	}
	
	@Value("5")
	public void setEmployeeExp(int employeeExp) {
		this.employeeExp = employeeExp;
	}
	public boolean isAllProjectStatus() {
		return allProjectStatus;
	}
	
	@Value("true")
	public void setAllProjectStatus(boolean allProjectStatus) {
		this.allProjectStatus = allProjectStatus;
	}
	public long getEmployeeBasicSalary() {
		return employeeBasicSalary;
	}
	@Value("5000")
	public void setEmployeeBasicSalary(long employeeBasicSalary) {
		this.employeeBasicSalary = employeeBasicSalary;
	}

	public long getIncrementSalary() {
		if(allProjectStatus == true) {
			employeeBasicSalary = employeeBasicSalary + 100;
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
