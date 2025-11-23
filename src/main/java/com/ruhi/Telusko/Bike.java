package com.ruhi.Telusko;

import org.springframework.stereotype.Component;

@Component
public class Bike implements Vehicle{
	@Override
	public void drive() {
		System.out.println("Bike chal rahi hain...");
	}
}
