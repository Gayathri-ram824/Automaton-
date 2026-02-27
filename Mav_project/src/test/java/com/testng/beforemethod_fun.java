package com.testng;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class beforemethod_fun {
	@BeforeMethod
	public void setup() {
		System.out.println("setup code");
	}
	@Test
	public void fun1() {
		System.out.println("function1");

	}
	@Test
	public void fun2() {
		System.out.println("function 2");

	}
	@AfterMethod
	public void teardown() {
		System.out.println("closing");

	}

}
