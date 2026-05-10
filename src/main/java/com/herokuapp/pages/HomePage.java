package com.herokuapp.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.herokuapp.base.BasePage;

public class HomePage extends BasePage {

	By abTesting = By.linkText("A/B Testing");
	By addRemoveElements = By.linkText("Add/Remove Elements");
	By brokenImages = By.linkText("Broken Images");
	By formAuthentication = By.linkText("Form Authentication");
	By pageHeading = By.className("heading");
	By pageSubHeading = By.tagName("h2");
	By allLinks = By.cssSelector("ul li a");

	public String getPageHeading() {
		System.out.println("Starting HomePage.getPageHeading()");
		return driver().findElement(By.className("heading")).getText();
	}

	public List<WebElement> getAllLinkElemets() {
		return driver().findElements(By.cssSelector("ul li a"));
	}

	public String getPageSubHeading() {
		return driver().findElement(By.tagName("h2")).getText();
	}

	public HomePage clickABTesting() {
		driver().findElement(abTesting).click();
		return this;
	}

	public HomePage clickAddRemoveElements() {
		driver().findElement(addRemoveElements).click();
		return this;
	}

	public HomePage clickBrokenImages() {
		driver().findElement(brokenImages).click();
		return this;
	}

	public FormAuthentication clickFormAuthentication() {
		driver().findElement(formAuthentication).click();
		return new FormAuthentication();
	}

	@Override
	public boolean isAt() {
		return driver().findElement(abTesting).isDisplayed();
	}
}
