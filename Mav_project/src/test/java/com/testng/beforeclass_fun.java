package com.testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class beforeclass_fun {
	@BeforeClass
	public void setup() {
		System.out.println("setup code..");
	}
	@Test
	public void fun1() {
		System.out.println("function1");
		
	}
	@Test
	public void fun2() {
		System.out.println("function2");
	}
	@AfterClass
	public void teardown() {
		System.out.println("closing");
	}

		
	}

