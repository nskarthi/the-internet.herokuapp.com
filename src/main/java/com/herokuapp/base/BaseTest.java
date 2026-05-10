package com.herokuapp.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.herokuapp.factory.BrowserDriverFactory;

public class BaseTest {
	protected static ThreadLocal<WebDriver> driver = new ThreadLocal<>();;
	protected WebDriverWait wait;

	@Parameters({ "browser" })
	@BeforeMethod(alwaysRun = true)
	public void setUp(@Optional("chrome") String browser) {
		boolean headless = false;
		System.out.println("Browser: " + browser);
		driver.set(new BrowserDriverFactory().createDriver(browser.toLowerCase(), headless));
		getDriver().get("https://the-internet.herokuapp.com/");
	}

	public WebDriver getDriver() {
		return driver.get();
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		if (getDriver() != null) {
			getDriver().quit();
			driver.remove();
		}
	}
}
