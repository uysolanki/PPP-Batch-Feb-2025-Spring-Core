package com.itp.app;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.model.Car;
import com.itp.model.Engine;

public class DriverAppForAutowire {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("resources/myBeans.xml");
		
		Car car2 =(Car)beanFactory.getBean("c4");
		System.out.println(car2);
		car2.carStart();	
	}

}
