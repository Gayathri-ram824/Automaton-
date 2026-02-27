package com.testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class annotation {
	@BeforeSuite
	public void setup_xml() {
		System.out.println("req in xmk file..");
	}
	@BeforeTest
	public void setup() {
		System.out.println("setup for chrome");
	}
	@BeforeClass
	public void Launchbrowser() {
		System.out.println("launge chrome browser");
	}
	@BeforeMethod
	public void login() {
		System.out.println("login to site");
	}
	@Test
	public void titletest() {
		System.out.println("site tilte test");
	}
	@AfterMethod
	public void logout() {
		System.out.println("log out from site");
	}
	@AfterClass
	public void deleteallcookies() {
		System.out.println("delete all cookies");
	}
	@AfterTest
	public void closechrome() {
		System.out.println("quit/close");
	}
	@AfterSuite
	public void generatereport() {
		System.out.println("report");


	}

}
