package com.mohan.spring_boot_learning.day13;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
		ApplicationContext context = 
				new ClassPathXmlApplicationContext("com/mohan/spring_boot_learning/day13/application-context.xml");
		
		Employee bean = context.getBean("emp",Employee.class);
		System.out.println(bean);
	}
}
