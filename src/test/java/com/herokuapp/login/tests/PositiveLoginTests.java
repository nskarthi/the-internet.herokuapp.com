package com.herokuapp.login.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.herokuapp.base.BaseTest;

public class PositiveLoginTests extends BaseTest {

	@Test
	public void loginTest() {
		System.out.println("Starting login test");
		getDriver().findElement(By.linkText("Form Authentication")).click();

		getDriver().findElement(By.name("username")).sendKeys("tomsmith");
		getDriver().findElement(By.name("password")).sendKeys("SuperSecretPassword!");
		getDriver().findElement(By.cssSelector("button.radius")).click();

		String flashMessage = getDriver().findElement(By.id("flash")).getText();
		System.out.println(flashMessage);
		Assert.assertTrue(flashMessage.contains("You logged into a secure area!"), "Not matching");

		getDriver().findElement(By.cssSelector(".icon-signout")).click();
	}

}
