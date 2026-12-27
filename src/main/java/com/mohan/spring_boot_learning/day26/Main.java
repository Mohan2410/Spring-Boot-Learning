package com.mohan.spring_boot_learning.day26;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/*
 *	A natural question arises: <context:component-scan> searches for stereotype annotations, but our classes also
	contain annotations like @Autowired and @Qualifier. How do these work without <context:annotation-config>?
	The answer is that <context:component-scan> internally imports <context:annotation-config>, so annotation
	processing works for every part of the class automatically.
	Note <context:component-scan> automatically enables annotation processing (such as @Autowired), so
	we do not need to configure the BeanPostProcessors manually. 
 */
public class Main {
	public static void main(String[] args) {
//		ApplicationContext context = new ClassPathXmlApplicationContext(
//				"com/mohan/spring_boot_learning/day26/application-context.xml");
//
//		A bean = context.getBean("a", A.class);
//		bean.m1();

		/*
		 * We are still writing <context:component-scan> inside an XML file. The next
		 * question is: how do we get rid of XML completely? For that, Spring gives us
		 * three types of IoC container:
		 * ClassPathXmlApplicationContext — used when
		 * you want to work with both annotations and an XML file.
		 * FileSystemXmlApplicationContext — loads the XML configuration from the file
		 * system instead of the classpath. 
		 * AnnotationConfigApplicationContext — used
		 * when you want to work with annotations only, with no XML file at all. How
		 * Does It Work Without XML? Without XML, we cannot write any BeanPostProcessor
		 * configuration. So how do annotations like @Autowired and the stereotype
		 * annotations still get processed, the way <context:component-scan> used to
		 * handle it? The answer is that AnnotationConfigApplicationContext enables all
		 * the required BeanPostProcessors internally by default. Because of this, no
		 * XML configuration file is needed.
		 */
		
		ApplicationContext context =  
				new AnnotationConfigApplicationContext("com.mohan.spring_boot_learning.day26");

		A bean = context.getBean("a", A.class);
		bean.m1();
	}
}
