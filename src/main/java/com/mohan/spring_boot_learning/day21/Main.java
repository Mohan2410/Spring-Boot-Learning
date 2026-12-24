package com.mohan.spring_boot_learning.day21;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = 
				new ClassPathXmlApplicationContext("com/mohan/spring_boot_learning/day21/application-context.xml");
		
		ShoppingStore bean = context.getBean("shoppingStore",ShoppingStore.class);
		System.out.println(bean);
		
	}
}
