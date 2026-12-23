
package com.mohan.spring_boot_learning.day18;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ApplicationContext context =
            new ClassPathXmlApplicationContext(
                "com/mohan/spring_boot_learning/day18/application-context.xml"
            );

        Student bean = context.getBean("student", Student.class);

        System.out.println(bean);

        bean.show();
    }
}
