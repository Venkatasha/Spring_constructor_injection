package com.kodnest.Spring2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Spring2Application {

	public static void main(String[] args) {
	ApplicationContext	ac=SpringApplication.run(Spring2Application.class, args);
	Employee e=ac.getBean(Employee.class);
	System.out.println(e);
	}

}
