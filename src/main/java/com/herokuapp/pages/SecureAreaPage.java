package com.herokuapp.pages;

import org.openqa.selenium.By;

import com.herokuapp.base.BasePage;

public class SecureAreaPage extends BasePage {
	By bannerText = By.id("flash");
	By headerText = By.tagName("h2");
	By subHeaderText = By.cssSelector(".subheader");
	By logoutButton = By.cssSelector(".icon-signout");

	public String getBannerText() {
		return driver().findElement(bannerText).getText();
	}

	public String getHeaderText() {
		return driver().findElement(headerText).getText();
	}

	public String getHSubeaderText() {
		return driver().findElement(subHeaderText).getText();
	}

	public FormAuthentication clickLogoutButton() {
		driver().findElement(logoutButton).click();
		return new FormAuthentication();
	}

	@Override
	public boolean isAt() {
		return driver().findElement(bannerText).isDisplayed();
	}
}
