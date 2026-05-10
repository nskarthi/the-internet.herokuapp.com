package com.herokuapp.base;

import org.openqa.selenium.WebDriver;

import com.herokuapp.factory.DriverManager;

public abstract class BasePage {
	protected WebDriver driver() {
		System.out.println("Inside BasePage.driver");
		return DriverManager.getDriver();
	}
	
	public abstract boolean isAt();
}
