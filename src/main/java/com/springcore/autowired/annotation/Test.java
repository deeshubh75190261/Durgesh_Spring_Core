package com.springcore.autowired.annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext(
				"com/springcore/autowired/annotation/autoAnnotationConfig.xml");

		Employee emp1 = context.getBean("emp", Employee.class);
//		Employee emp1 = (Employee) context.getBean("emp");

		System.out.println(emp1);

	}

}
