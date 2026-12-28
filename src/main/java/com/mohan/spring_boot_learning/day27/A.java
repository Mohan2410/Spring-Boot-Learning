package com.mohan.spring_boot_learning.day27;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("myClass")
@Scope("prototype")
public class A {
	private A() {
		
	}
	public void m1() {
		System.out.println("A class m1 method is executed");
	}
}
