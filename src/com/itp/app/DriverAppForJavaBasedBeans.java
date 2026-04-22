package com.itp.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.itp.config.MyBeans;
import com.itp.model.Car;
import com.itp.model.Player;

public class DriverAppForJavaBasedBeans {

	public static void main(String[] args) {
		ApplicationContext beanFactory = new AnnotationConfigApplicationContext(MyBeans.class);
		
//		Engine eng1 =(Engine)beanFactory.getBean("engineUsingSDI");
//		System.out.println(eng1);
//		
//		Engine eng2 =(Engine)beanFactory.getBean("e1");
//		System.out.println(eng2);
		
		Car car1 =beanFactory.getBean("c1",Car.class);
		System.out.println(car1);
		
		
		Player player =beanFactory.getBean(Player.class);
		System.out.println(player);
		
	
	}

}
