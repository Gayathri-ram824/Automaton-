package com.testng;

import org.testng.annotations.Test;

public class Attributies {
	@Test(priority = 0,description = "this is reg page...")//by description we can print it in output
	public void one() {
		System.out.println("Reg");
	}
	@Test(priority = 1,invocationCount = 4)//the function will be run 4 times 
	public void two() {
		System.out.println("login fun");
	}
	@Test(priority = 2)
	public void three() {
		System.out.println("Home page");
	}
	@Test(priority = 3,enabled = false)//not run this function
	public void four() {
		System.out.println("add to cart");
	}
	@Test(priority = 4,timeOut = 4)//if the page is not loaded in given time, then it will be skip
	public void five() {
		System.out.println("logout.....");
	}
	@Test(priority = 6)
	public void register() {
		System.out.println("Registered");
		//reg form
	}
	@Test(priority = 5,dependsOnMethods = "register" )//this func only run after register
	public void login() {
		System.out.println("login...");
	}

}
