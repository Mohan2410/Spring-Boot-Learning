package com.mohan.spring_boot_learning.day20;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = 
				new ClassPathXmlApplicationContext("com/mohan/spring_boot_learning/day20/application-context.xml");
		
				Hospital bean = context.getBean("hospital",Hospital.class);
				System.out.println(bean);
	}
}	
