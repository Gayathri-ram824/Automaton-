package com.assertion;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assert_same_notsame {
	@Test
	 public void testAssertSame() {
	 String str1 = "Hello";
	 String str2 = str1; // Reference the same object
	 Assert.assertSame(str1, str2, "Objects are not the same");
	 }
	@Test
	 public void testAssertNotSame() {
	 String str3 = new String("Hello");
	 String str4 = new String("Hello");
	 Assert.assertNotSame(str3, str4, "Objects are the same");
	 }

}
