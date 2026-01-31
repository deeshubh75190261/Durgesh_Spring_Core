package com.springcore.lifeCycle;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {

		// Called destroy() call pre shutdown hook
		AbstractApplicationContext context = new ClassPathXmlApplicationContext(
				" com/springcore/lifeCycle/lifeCycleConfig.xml");

//		Samosa sm1 = (Samosa) context.getBean("s1");
//		System.out.println(sm1);
		context.registerShutdownHook();

		System.out.println("+++++++++++++++++++++++++++++++++++++++++");

		Pepsi ps1 = (Pepsi) context.getBean("p1");

		System.out.println(ps1);

		System.out.println("+++++++++++++++++++++++++++++++++++++++++++++");

		Example ex1 = (Example) context.getBean("e1");
		
		System.out.println(ex1);
	}

}
