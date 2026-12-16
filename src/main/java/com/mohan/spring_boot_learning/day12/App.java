package com.mohan.spring_boot_learning.day12;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
		ApplicationContext context = 
				new ClassPathXmlApplicationContext("com/mohan/spring_boot_learning/day12/application-context.xml");
		
		Student bean = context.getBean("student",Student.class);
		System.out.println(bean);
	}
}
