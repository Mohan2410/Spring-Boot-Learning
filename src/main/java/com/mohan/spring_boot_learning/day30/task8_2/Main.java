package com.mohan.spring_boot_learning.day30.task8_2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = 
				new AnnotationConfigApplicationContext("com.mohan.spring_boot_learning.day30.task8_2");
		
		Bank bean = context.getBean("bankDetails",Bank.class);
		System.out.println(bean);
		bean.bankDetails();
	}
}
