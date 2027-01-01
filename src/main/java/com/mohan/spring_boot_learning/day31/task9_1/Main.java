package com.mohan.spring_boot_learning.day31.task9_1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = 
				new AnnotationConfigApplicationContext("com.mohan.spring_boot_learning.day31.task9_1");
		
		Employee bean = context.getBean("empDetails",Employee.class);
		System.out.println(bean);
		bean.displayEmployeeDetails();
	}
}
