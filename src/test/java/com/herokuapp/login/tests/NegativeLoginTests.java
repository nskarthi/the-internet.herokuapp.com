package com.herokuapp.login.tests;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.herokuapp.base.BaseTest;
import com.herokuapp.pages.HomePage;

public class NegativeLoginTests extends BaseTest {

	@Parameters({ "username", "password", "expectedMessage" })
	@Test
	public void loginNegativeTest(String username, String password, String expectedMessage) {
		HomePage homePage = new HomePage();
		String errorText = homePage.clickFormAuthentication().
			enterUsername(username).
			enterPassword(password).
			clickLoginButton().
			getErrorText();

		Assert.assertTrue(errorText.contains(expectedMessage), "Mismatch in the error message");
	}

}
