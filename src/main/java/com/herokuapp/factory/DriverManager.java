package com.herokuapp.factory;

import org.openqa.selenium.WebDriver;

public class DriverManager {
	private static ThreadLocal<WebDriver> dr = new ThreadLocal<>();

	public static WebDriver getDriver() {
		System.out.println("Inside DriverManager.getDriver(): " + dr.get());
		return dr.get();
	}

	public static void setDriver(WebDriver driver) {
		System.out.println("Inside DriverManager.setDriver()");
		dr.set(driver);
	}

	public static void unload() {
		dr.remove();
	}
}
