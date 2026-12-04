package com.shankar.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootFirstApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringBootFirstApplication.class, args);
//		System.out.println("Hello World");
		
		// write class name
		DI_Test di = context.getBean(DI_Test.class);
		di.code();
		
//		DI_Test di1 = context.getBean(DI_Test.class);
//		di1.code();

//		Laptop lp = context.getBean(Laptop.class);
//		lp.compile();		
	}

}
