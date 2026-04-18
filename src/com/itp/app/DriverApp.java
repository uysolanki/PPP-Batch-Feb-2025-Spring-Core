package com.itp.app;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.model.Car;
import com.itp.model.Engine;

public class DriverApp {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("resources/myBeans.xml");
		Engine e1 = (Engine)beanFactory.getBean("e1");
		System.out.println(e1);
		
		Engine e2 =(Engine)beanFactory.getBean("e2");
		System.out.println(e2);
		
		Car car1 =(Car)beanFactory.getBean("c1");
		System.out.println(car1);
		
		Car car2 =(Car)beanFactory.getBean("c2");
		System.out.println(car2);
		
	}

}
