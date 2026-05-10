package com.herokuapp.pages;

import org.openqa.selenium.By;

import com.herokuapp.base.BasePage;

public class FormAuthentication extends BasePage {
	By pageHeading = By.tagName("h2");
	By username = By.id("username");
	By password = By.id("password");
	By login_button = By.cssSelector("button.radius");
	By errorBanner = By.id("flash");

	public FormAuthentication enterUsername(String input) {
		driver().findElement(username).sendKeys(input);
		return this;
	}

	public FormAuthentication enterPassword(String input) {
		driver().findElement(password).sendKeys(input);
		return this;
	}

	public FormAuthentication clickLoginButton() {
		driver().findElement(login_button).click();
		return this;
	}

	public String getErrorText() {
		return driver().findElement(errorBanner).getText();
	}

	@Override
	public boolean isAt() {
		return driver().findElement(pageHeading).isDisplayed();
	}

}
