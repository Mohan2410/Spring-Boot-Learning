package com.mohan.spring_boot_learning.day06;

import org.hibernate.internal.build.AllowSysOut;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/mohan/spring_boot_learning/day06/application-context.xml");
		Student bean = context.getBean("studentData",Student.class);
		System.out.println(bean);
	}
}
