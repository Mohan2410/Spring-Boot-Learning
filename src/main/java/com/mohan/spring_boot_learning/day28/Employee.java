package com.mohan.spring_boot_learning.day28;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("forAllEmployee")
@Scope("prototype")
public class Employee {
	
	@Value("Mohan")
	private String employeeName;
	
	@Value("20CM035")
	private String employeeId;
	
	@Value("5")
	private int employeeExp;
	
	@Value("true")
	private boolean allProjectStatus;
	
	@Value("5000")
	private long employeeBasicSalary;
	
	
	public long getIncrementSalary() {
		if(allProjectStatus) {
			employeeBasicSalary = employeeBasicSalary +10000;
		}
		return employeeBasicSalary;
	}

	@Override
	public String toString() {
		return "Employee [employeeName=" + employeeName + ", employeeId=" + employeeId + ", employeeExp=" + employeeExp
				+ ", allProjectStatus=" + allProjectStatus + ", employeeBasicSalary=" + employeeBasicSalary + "]";
	}
	
	
}
