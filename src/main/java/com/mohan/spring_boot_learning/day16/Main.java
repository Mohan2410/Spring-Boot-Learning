package com.mohan.spring_boot_learning.day16;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = 
				new ClassPathXmlApplicationContext("com/mohan/spring_boot_learning/day16/application-context.xml");
		
		Mobile bean = context.getBean("mobile",Mobile.class);
		System.out.println(bean);
	}
}
