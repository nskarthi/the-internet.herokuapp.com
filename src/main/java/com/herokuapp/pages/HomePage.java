package com.herokuapp.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

	WebDriver driver;
	By abTesting = By.linkText("A/B Testing");
	By addRemoveElements = By.linkText("Add/Remove Elements");
	By brokenImages = By.linkText("Broken Images");

	public HomePage(WebDriver driver) {
		this.driver = driver;
	}

	private void clickABTesting() {
		driver.findElement(abTesting).click();
	}

	private void clickAddRemoveElements() {
		driver.findElement(addRemoveElements).click();
	}

	private void clickBrokenImages() {
		driver.findElement(brokenImages).click();
	}
}
