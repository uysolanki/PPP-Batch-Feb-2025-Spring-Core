package com.itp.app;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.model.Player;

public class DriverAppForBeanLC {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("resources/myBeans.xml");
		
		Player player1 =(Player)beanFactory.getBean("p1");
		System.out.println(player1);
		
		beanFactory.registerShutdownHook();
	
	}

}
