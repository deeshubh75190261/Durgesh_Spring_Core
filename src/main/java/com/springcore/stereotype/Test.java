package com.springcore.stereotype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext(
				"com/springcore/stereotype/stereotypeCollection.xml");

		Student std1 = context.getBean("std", Student.class);
		System.out.println(std1);
		System.out.println(std1.getAddresses().getClass());
		System.out.println("++++++++++++++++++++++++++++++++++++\n");

		System.out.println("Hash code For Student 1 : " + std1.hashCode());

		Student std2 = context.getBean("std", Student.class);

		System.out.println("Hash code For Student 2 : " + std2.hashCode());

		System.out.println("++++++++++++++++++++++++++++++++++++\n");

		Teacher teach = context.getBean("teacher", Teacher.class);
		Teacher teach1 = context.getBean("teacher", Teacher.class);

		System.out.println(teach.hashCode());
		System.out.println(teach1.hashCode());
	}

}
