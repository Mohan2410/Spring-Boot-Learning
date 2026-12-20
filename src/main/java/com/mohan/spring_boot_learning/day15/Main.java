package com.mohan.spring_boot_learning.day15;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = 
				new ClassPathXmlApplicationContext("com/mohan/spring_boot_learning/day15/application-context.xml");
		
		A bean1 = context.getBean("a",A.class);
		A bean2 = context.getBean("a",A.class);
		
		System.out.println("Is haschCode is same?");
		
		System.out.println("Ans: "+(bean1.hashCode() == bean2.hashCode()));
		
		System.out.println(bean1.hashCode());
		System.out.println(bean2.hashCode());
		
		Runnable r1 = ()->{
			SingleTonProgram ref = SingleTonProgram.getInstance();
			System.out.println(Thread.currentThread().getName());
			System.out.println(ref.hashCode());
		};
		
		Thread t1 = new Thread(r1);
		Thread t2 = new Thread(r1);
		
		t1.start();
		t2.start();
	}
	
}
