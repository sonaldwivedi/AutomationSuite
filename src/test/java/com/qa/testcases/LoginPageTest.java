package com.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {

	@Test
	public void validLogin() {
		try {
			lp.login("admin", "admin123");
			System.out.println("Valid login");
		}catch (Exception e) {
			Assert.fail("Unexpected exception: "+e.getMessage());
		}
	}

}
