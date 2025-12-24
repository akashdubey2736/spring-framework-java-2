package com.jeumots.spring_framework_java;

import org.springframework.stereotype.Component;

@Component
public class Desktop implements Computer {

	@Override
	public void run() {
		System.out.println("Laptop created");

	}

}
