package com.assertion;

import org.testng.Assert;
import org.testng.annotations.Test;

public class assetequals_assertnotequals {
	@Test
	public void assertEquals() {
		int actual=5;
		int expected=5;
		Assert.assertEquals(actual,expected,"Value are not equal");
	}
	@Test
	public void assertNotEquals() {
		int actual=5;
		int expected=5;
		Assert.assertNotEquals(actual, expected,"Vlues are same");
	}

}
