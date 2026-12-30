package com.mohan.spring_boot_learning.day30.task8_3;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = 
				new AnnotationConfigApplicationContext("com.mohan.spring_boot_learning.day30.task8_3");
		
			ApplicationDetails bean = context.getBean("configurationDetails",ApplicationDetails.class);
			System.out.println(bean);
	}
}
