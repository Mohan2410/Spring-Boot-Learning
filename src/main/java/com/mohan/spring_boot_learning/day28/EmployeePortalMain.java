package com.mohan.spring_boot_learning.day28;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class EmployeePortalMain {
	public static void main(String[] args) {
		ApplicationContext context = 
				new AnnotationConfigApplicationContext("com.mohan.spring_boot_learning.day28");
		
		EmployeePortal bean = context.getBean("forAllEmployeeSetter",EmployeePortal.class);
		System.out.println(bean.getIncrementSalary());
		System.out.println(bean);
	}
}
