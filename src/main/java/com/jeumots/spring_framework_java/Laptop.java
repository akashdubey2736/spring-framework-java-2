package com.jeumots.spring_framework_java;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Laptop implements Computer {

	public void run() {
		System.out.println("Laptop created");
		}

}
