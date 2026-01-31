package com.springcore.collections;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class CollectionMain {

	public static void main(String[] args) {

		System.out.println("Welcome in Collection");

		ApplicationContext context = new ClassPathXmlApplicationContext(
				"com/springcore/collections/collectionConfig.xml");

		Employee empl1 = (Employee) context.getBean("emp1");

		System.out.println(empl1.getName());
		System.out.println(empl1.getPhones());
		System.out.println(empl1.getAddresses());
		System.out.println(empl1.getCources());
		System.out.println(empl1.getProps());

	}

}
