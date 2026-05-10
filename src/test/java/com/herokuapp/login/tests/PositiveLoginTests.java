package com.herokuapp.login.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.herokuapp.base.BaseTest;
import com.herokuapp.pages.FormAuthentication;
import com.herokuapp.pages.HomePage;
import com.herokuapp.pages.SecureAreaPage;

public class PositiveLoginTests extends BaseTest {

	@Test
	public void loginTest() throws InterruptedException {
		System.out.println("Starting login test");
		HomePage homePage = new HomePage();

		homePage.clickFormAuthentication().
			enterUsername("tomsmith").
			enterPassword("SuperSecretPassword!").
			clickLoginButton();
		
		SecureAreaPage secureAreaPage = new SecureAreaPage();
		String flashMessage = secureAreaPage.getBannerText();
		System.out.println("Flash Message: " + flashMessage);
		Assert.assertTrue(flashMessage.contains("You logged into a secure area!"), "Not matching");

		FormAuthentication formAuthentication = secureAreaPage.clickLogoutButton();
		Assert.assertTrue(formAuthentication.isAt(), "Form AuthenticationPage not loaded");
	}

}
