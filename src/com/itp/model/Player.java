package com.itp.model;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component  //IOC container will create a bean for the component classes using default constructor 
            //stereotype annotations @Service business logic  @Service==@Component
            // Database   @Repository						  @Repository==@Component
			
public class Player// implements InitializingBean,DisposableBean
{

	private int jno;
	private String pname;
	private int mp;
	private int rs;
	
	public Player() {}
	public Player(int jno, String pname, int mp, int rs) {
		this.jno = jno;
		this.pname = pname;
		this.mp = mp;
		this.rs = rs;
		System.out.println("All Args Constructor of Player Invoked");
	}
	public int getJno() {
		return jno;
	}
	public void setJno(int jno) {
		this.jno = jno;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public int getMp() {
		return mp;
	}
	public void setMp(int mp) {
		this.mp = mp;
	}
	public int getRs() {
		return rs;
	}
	public void setRs(int rs) {
		this.rs = rs;
	}
	@Override
	public String toString() {
		return "Player [jno=" + jno + ", pname=" + pname + ", mp=" + mp + ", rs=" + rs + "]";
	}
//	@Override
//	public void destroy() throws Exception {
//		System.out.println("Just Before Object Destroy");
//		
//	}
//	@Override
//	public void afterPropertiesSet() throws Exception {
//		System.out.println("Immediately after COnstructor");
//		
//	}
	

	@PreDestroy
	public void night() {
		System.out.println("Just Before Object Destroy");
		
	}

	@PostConstruct
	public void morning() {
		System.out.println("Immediately after COnstructor");
		
	}
	
	
}
