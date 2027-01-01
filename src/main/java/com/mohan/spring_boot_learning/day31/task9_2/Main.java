package com.mohan.spring_boot_learning.day31.task9_2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = 
				new AnnotationConfigApplicationContext("com.mohan.spring_boot_learning.day31.task9_2");
		
			Product bean = context.getBean("productBean",Product.class);
			System.out.println(bean);
			
			bean.displayProductDetails();
			System.out.println("Total Bill: "+bean.calculateBill());

		}
}
