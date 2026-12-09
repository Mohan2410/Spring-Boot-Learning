package com.nit;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
    		ApplicationContext context = new ClassPathXmlApplicationContext("com/nit/application-context.xml");
    		Customer bean = context.getBean("customer",Customer.class);
    		
    		System.out.println(bean);
    		
    		bean.purchaseProduct();
    }
}
