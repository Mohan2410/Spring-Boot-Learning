package com.mohan.spring_boot_learning.day19;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = 
				new ClassPathXmlApplicationContext("com/mohan/spring_boot_learning/day19/application-context.xml");
		
		College bean = context.getBean("clg",College.class);
		System.out.println(bean);
	}
}
