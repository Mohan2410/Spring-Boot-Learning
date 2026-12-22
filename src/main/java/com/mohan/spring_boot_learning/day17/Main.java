package com.mohan.spring_boot_learning.day17;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		
		/*
		 * Circular Dependency
		 * |- we get using constructor injection bcoz it create the object and inject the value at a time 
		 * 	  what if we have a three class and these three are depend on each other then we get the Circular Dependency 
		 *    and throw the Exception "BeanCurrentlyInCreationException"
		 *    
		 * |- It is solve by setter bcoz it create the object first using the default constructor 
		 * 	  and then inject or set the value
		 * 
		 * |- Setter has on issue 
		 * |- Constructor injection makes a dependency mandatory
		 * |- Setter injection makes the a dependency optional by default
		 * */
		
		ApplicationContext context = 
				new ClassPathXmlApplicationContext("com/mohan/spring_boot_learning/day17/application-context.xml");
		
		A bean = context.getBean("a",A.class);
		System.out.println(bean);
	}
}
