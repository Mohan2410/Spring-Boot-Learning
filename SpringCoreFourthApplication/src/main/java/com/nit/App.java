package com.nit;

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
        System.out.println("With spring approach");
        ApplicationContext context = new ClassPathXmlApplicationContext("com/nit/application-context.xml");
        
        Student bean = context.getBean("studentData",Student.class);
        System.out.println(bean);
    }
}
