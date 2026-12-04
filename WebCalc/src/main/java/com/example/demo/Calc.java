package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Calc {
	
	@GetMapping("calc/{type}/{a}/{b}")
	public int calculation(@PathVariable String type,@PathVariable int a,@PathVariable int b) {
		if(type.equals("addition")) {
			System.out.println("Calculation calculation...");
			System.out.println("adding");
			return a+b;
		}
		if(type.equals("substraction")) {
			System.out.println("substract");
			return a-b;
		}
		if(type.equals("mul")) {
			System.out.println("multiplying");
			return a*b;
		}
		if(type.equals("div")) {
			System.out.println(("division"));
			return a/b;
		}
		return 500;
	}

}
