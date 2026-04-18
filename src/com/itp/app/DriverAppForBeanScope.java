package com.itp.app;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.model.Car;
import com.itp.model.Engine;

public class DriverAppForBeanScope {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("resources/myBeans.xml");
	
		System.out.println("Hi");
		
		Engine eng1 = (Engine)beanFactory.getBean("e1");
		System.out.println(eng1);
		
		Engine eng2 =(Engine)beanFactory.getBean("e1");
		System.out.println(eng2);
		
		System.out.println(eng1==eng2);
		
		
		
	}

}
