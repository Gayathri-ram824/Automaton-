package com.testng;

import org.testng.annotations.Test;

public class groups {
	@Test(groups = {"smoke"})
	public void one() {
		System.out.println("one..");
	}
	@Test(groups= {"smoke"})
	public void two() {
		System.out.println("two..");
	}
	@Test(groups= {"regression"})
	public void three() {
		System.out.println("three..");
		}

}
