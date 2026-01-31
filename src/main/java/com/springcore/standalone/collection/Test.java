package com.springcore.standalone.collection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext(
				"com/springcore/standalone/collection/standaloneCollection.xml");

		Person person1 = (Person) context.getBean("person");

		System.out.println(person1);
		System.out.println(person1.getFriends().getClass());
		System.out.println(person1.getFeeStructure().getClass());
		System.out.println(person1.getProperty().getClass());

	}

}
