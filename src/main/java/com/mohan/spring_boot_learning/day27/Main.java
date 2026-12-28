package com.mohan.spring_boot_learning.day27;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;


public class Main {
	public static void main(String[] args) {
		ApplicationContext context = 
				new AnnotationConfigApplicationContext("com.mohan.spring_boot_learning.day27");
		
		A bean = context.getBean("myClass",A.class);
		System.out.println(bean.hashCode());
		
		A bean2 = context.getBean("myClass",A.class);
		System.out.println(bean2.hashCode());
		
		System.out.println(bean == bean2);
		
	}
}
