package com.herokuapp.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.herokuapp.factory.BrowserDriverFactory;
import com.herokuapp.factory.DriverManager;

public class BaseTest {

	@Parameters({ "browser" })
	@BeforeMethod(alwaysRun = true)
	public void setUp(@Optional("chrome") String browser) {
		boolean headless = false;
		System.out.println("Browser: " + browser);
		WebDriver rawDriver = new BrowserDriverFactory().createDriver(browser.toLowerCase(), headless);
		DriverManager.setDriver(rawDriver);
		DriverManager.getDriver().get("https://the-internet.herokuapp.com/");
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		if (DriverManager.getDriver() != null) {
			DriverManager.getDriver().quit();
			DriverManager.unload();
		}
	}
}
