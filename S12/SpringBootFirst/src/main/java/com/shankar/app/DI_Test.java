package com.shankar.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component 
public class DI_Test {
	
	@Autowired
	Laptop laptop;

	public void code() {
		System.out.println("Coding");
		laptop.compile();
	}
}