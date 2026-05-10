package com.herokuapp.login.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.herokuapp.base.BaseTest;

public class NegativeLoginTests extends BaseTest {

	@Parameters({ "username", "password", "expectedMessage" })
	@Test
	public void loginNegativeTest(String username, String password, String expectedMessage) {
		getDriver().findElement(By.linkText("Form Authentication")).click();

		getDriver().findElement(By.name("username")).sendKeys(username);
		getDriver().findElement(By.name("password")).sendKeys(password);
		getDriver().findElement(By.cssSelector("button.radius")).click();

		String flashMessage = getDriver().findElement(By.id("flash")).getText();
		System.out.println("Actual: " + flashMessage);
		System.out.println("Expected: " + expectedMessage);
		Assert.assertTrue(flashMessage.contains(expectedMessage), "Not matching");
	}

}
