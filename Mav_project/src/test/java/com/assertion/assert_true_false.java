package com.assertion;

import org.testng.Assert;
import org.testng.annotations.Test;

public class assert_true_false {
	@Test
	public void assertTrue() {
		boolean val=5<3;
		Assert.assertTrue(val,"condition is fail");
	}
	@Test
	public void assrtfail() {
		boolean val1=5>3;
		Assert.assertTrue(val1,"condition is true");
	}

}
