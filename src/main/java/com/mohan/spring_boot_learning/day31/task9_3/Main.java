package com.mohan.spring_boot_learning.day31.task9_3;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = 
				new ClassPathXmlApplicationContext("com/mohan/spring_boot_learning/day31/task9_3/application-context.xml");
		
		Student bean = context.getBean("student",Student.class);
		System.out.println(bean);
		
		bean.setStudentId(1010);
		bean.setStudentName("Mohan");
		bean.setMarks1(88);
		bean.setMarks2(54);
		bean.setMarks3(78);
		
		bean.displayResult();
	}
}
	