package com.assertion;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft_Assertion {
	@Test
	 public void testSoftAssertion() {
	 SoftAssert softAssert = new SoftAssert();
	 
	 int actual = 5;
	 int expected = 10;
	 // Soft assertion does not stop execution if it fails
	 softAssert.assertEquals(actual, expected, "Values are not equal");
	// This code will still be executed even if the assertion fails
	 System.out.println("This will be printed even if the assertion fails.");
	 // Another soft assertion
	 String actualStr = "TestNG";
	 String expectedStr = "testng";
	 softAssert.assertEquals(actualStr, expectedStr, "Strings are not equal (case-sensitive)");
	 // After all assertions, we need to call assertAll() to report any failures
	 softAssert.assertAll();
	 }

}
