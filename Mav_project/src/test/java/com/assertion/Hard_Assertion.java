package com.assertion;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Hard_Assertion {
	@Test
	 public void testHardAssertion() {
	 int actual = 5;
	 int expected = 10;
	 // This is a hard assertion
	 Assert.assertEquals(actual, expected, "Values are not equal");
	 // This code will not be executed if the assertion fails
	 System.out.println("This will not be printed if the assertion fails.");
	 }

}
