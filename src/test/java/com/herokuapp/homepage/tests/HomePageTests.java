package com.herokuapp.homepage.tests;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.herokuapp.base.BaseTest;

public class HomePageTests extends BaseTest {

	@Test
	public void page_elements_test() {
		String heading = getDriver().findElement(By.className("heading")).getText();
		String sub_heading = getDriver().findElement(By.tagName("h2")).getText();
		Assert.assertTrue(heading.equals("Welcome to the-internet"), "header text doesn't match");
		Assert.assertTrue(sub_heading.equals("Available Examples"), "sub-header text doesn't match");
	}

	@Test
	public void broken_links_test() {
		List<WebElement> allLinks = getDriver().findElements(By.cssSelector("ul li a"));
		List<WebElement> brokenLinks = new ArrayList<>();

		for (WebElement element : allLinks) {
			String url = element.getAttribute("href");
			String link_text = element.getText();

			if (url == null || url.isEmpty()) {
				System.out.println("URL is empty or not configured");
			} else {
				try {
					HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
					connection.setRequestMethod("HEAD");
					connection.connect();

					int responseCode = connection.getResponseCode();
					if (responseCode != 200)
						brokenLinks.add(element);

					System.out.println(link_text + " (" + url + ") --> " + responseCode);

				} catch (Exception e) {
					System.out.println("Error: " + e.getMessage());
				}
			}
		}
		System.out.println(brokenLinks);
		Assert.assertTrue(brokenLinks.size() == 0, "There are brokenlinks: " + brokenLinks);
	}

}
