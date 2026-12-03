package com.nit.day07;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    		ApplicationContext context = new ClassPathXmlApplicationContext("com/nit/day07/application-context.xml");
    		
    		Employee bean = context.getBean("emp",Employee.class);
    		
    		System.out.println(bean);
    
    }
}
