package com.mohan.spring_boot_learning.day25;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = 
				new ClassPathXmlApplicationContext("com/mohan/spring_boot_learning/day25/application-context.xml");
		
//		Address bean2 = context.getBean("address",Address.class);
		
		Student bean = context.getBean("student",Student.class);
		System.out.println(bean);
		
	}
}
