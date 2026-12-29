package com.mohan.spring_boot_learning.day29;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main{
	public static void main(String[] args) {
		ApplicationContext context = 
				new AnnotationConfigApplicationContext("com.mohan.spring_boot_learning.day29");
		
		EmployeePortal bean1 = context.getBean("forAllEmployee",EmployeePortal.class);
		System.out.println(bean1.incrementSalary());
		
		System.out.println(bean1);
	}
}
