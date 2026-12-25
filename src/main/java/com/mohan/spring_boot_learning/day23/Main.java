package com.mohan.spring_boot_learning.day23;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context =
				new ClassPathXmlApplicationContext("com/mohan/spring_boot_learning/day23/application-context.xml");
		
//		Motar bean = context.getBean("motar",Motar.class);
//		System.out.println(bean);
		
		Robot bean = context.getBean("robot",Robot.class);
		System.out.println(bean);
	}
}
