package com.itp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

import com.itp.model.Car;
import com.itp.model.Engine;
import com.itp.model.Tyre;

@Configuration
@ComponentScan(basePackages = "com.itp.model")
public class MyBeans {
	
	@Bean(name="e1")
	@Scope("prototype")
	
	public Engine engineUsingCDI() {
		Engine engine=new Engine(1500,"Toyota","Petrol");
		return engine;
	}
	
	@Bean(name="e2")
	@Scope("prototype")
	@Primary
	public Engine engineUsingSDI() {
		Engine engine=new Engine();
		engine.setEngineCC(2500);
		engine.setEngineMfgName("Tesla");
		engine.setEngineType("Electric");
		return engine;
	}

	
	@Bean(name="t1")
	@Scope("prototype")
	public Tyre tyreUsingCDI() {
		Tyre tyre=new Tyre(25,"MRF","Rubber");
		return tyre;
	}
	
	@Bean(name="t2")
	@Scope("prototype")
	public Tyre tyreUsingSDI() {
		Tyre tyre=new Tyre();
		tyre.setTyreMaterial("Carbon Fiber");
		tyre.setTyreMfgName("Ceat");
		tyre.setTyreRadius(27);
		return tyre;
	}
	
	@Scope("prototype")
	@Bean(name="c1")
	public Car carUsingCDI() {
		Car car=new Car("Q3","Audi","White",100.0);
		return car;
	}
}
