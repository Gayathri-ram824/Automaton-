package com.assertion;

import org.testng.Assert;
import org.testng.annotations.Test;

public class assert_null_notnull {
	@Test
	public void testAssertNull() {
		Object obj = null;
		Assert.assertNull(obj,"objuct is not null");
	}
	@Test
	public void testAssertNotNull() {
		 Object obj = new Object();
		 Assert.assertNotNull(obj, "Object is null");
		 }

}
