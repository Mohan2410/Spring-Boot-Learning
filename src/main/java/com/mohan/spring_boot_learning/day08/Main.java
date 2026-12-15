package com.mohan.spring_boot_learning.day08;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//Bean Life Cycle

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = 
				new ClassPathXmlApplicationContext("com/mohan/spring_boot_learning/day08/application-context.xml");
		
		A bean = context.getBean("a",A.class);
		System.out.println(bean);
	}
}
