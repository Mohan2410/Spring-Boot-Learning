package com.mohan.spring_boot_learning.day07;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = 
				new ClassPathXmlApplicationContext("com/mohan/spring_boot_learning/day07/application-context.xml");
		Rectangle bean = context.getBean("rectangle",Rectangle.class);
		
		System.out.println(bean);
		
		bean.cleanUp();
		
		System.out.println("After clean up:");
		System.out.println(bean);
	}
}
