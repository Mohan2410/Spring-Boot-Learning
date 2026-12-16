package com.mohan.spring_boot_learning.day11;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
		ApplicationContext context = 
				new ClassPathXmlApplicationContext("com/mohan/spring_boot_learning/day11/application-context.xml");
		
		Robot robot = context.getBean("robot1", Robot.class);
		System.out.println(robot);
		
		
	}
}
