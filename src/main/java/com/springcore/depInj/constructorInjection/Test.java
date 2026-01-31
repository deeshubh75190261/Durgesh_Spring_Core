package com.springcore.depInj.constructorInjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext(
				"com/springcore/depInj/constructorInjection/ciConfig.xml");

		Person pers1 = (Person) context.getBean("person1");
		Addition add = (Addition) context.getBean("add1");

		System.out.println(pers1);
		add.doSum();

	}

}
