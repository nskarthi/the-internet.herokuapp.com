package com.herokuapp.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;

public class BrowserDriverFactory {

	WebDriver driver;

	public WebDriver createDriver(String browser, Boolean headless) {
		System.out.println("Starting createDriver: " + driver);
		switch (browser) {
		case "firefox":
			FirefoxOptions firefoxOptions = new FirefoxOptions();
			if (headless)
				firefoxOptions.addArguments("-headless");
			driver = new FirefoxDriver(firefoxOptions);
			break;
		case "edge":
			EdgeOptions edgeOptions = new EdgeOptions();
			if (headless)
				edgeOptions.addArguments("-headless");
			driver = new EdgeDriver(edgeOptions);
			break;
		case "safari":
			SafariOptions safariOptions = new SafariOptions();
			// SafariOptions does not support addArguments("-headless")
			driver = new SafariDriver(safariOptions);
			break;
		case "chrome":
		default:
			ChromeOptions chromeOptions = new ChromeOptions();
			if (headless) {
				chromeOptions.addArguments("--headless=new");
				// Recommended for Jenkins Linux nodes
				chromeOptions.addArguments("--no-sandbox");
				// Prevents memory issues in Docker/CI
				chromeOptions.addArguments("--disable-dev-shm-usage");
			}
			driver = new ChromeDriver(chromeOptions);
			break;
		}
		System.out.println("Ending createDriver: " + driver);
		return driver;
	}
}
