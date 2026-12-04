package com.nit.day07;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args)
    {
        ApplicationContext context= new ClassPathXmlApplicationContext("com/nit/day07/application-context.xml");
        
        Student bean = context.getBean("stud",Student.class);
        Student bean1 = context.getBean("stud1",Student.class);
        Student bean2 = context.getBean("stud2",Student.class);
        Student bean3 = context.getBean("stud3",Student.class);
        
        System.out.println(bean);
        System.out.println(bean1);
        System.out.println(bean2);
        System.out.println(bean3);
    }
}
