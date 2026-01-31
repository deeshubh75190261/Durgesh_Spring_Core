package com.springcore.expressiontype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext(
				"com/springcore/expressiontype/expressiontype.xml");

		Demo demo = context.getBean("demo", Demo.class);
		System.out.println(demo);
		System.out.println("+++++++++++++++++++++++++\n");
		
		

	}

}
