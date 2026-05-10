package com.herokuapp.homepage.tests;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.herokuapp.base.BaseTest;
import com.herokuapp.pages.HomePage;
import com.herokuapp.utils.Utilities;

public class HomePageTests extends BaseTest {

	@Test
	public void page_elements_test() {
		System.out.println("Starting page_elements_test");
		HomePage homePage = new HomePage();
		String heading = homePage.getPageHeading();
		String subHeading = homePage.getPageSubHeading();
		Assert.assertTrue(heading.equals("Welcome to the-internet"), "header text doesn't match");
		Assert.assertTrue(subHeading.equals("Available Examples"), "sub-header text doesn't match");
	}

	@Test
	public void broken_links_test() {
		System.out.println("Starting broken_links_test");
		HomePage homePage = new HomePage();
		List<WebElement> allLinks = homePage.getAllLinkElemets();
		List<WebElement> brokenLinks = new ArrayList<>();

		for (WebElement element : allLinks) {
			String url = element.getAttribute("href");
			String link_text = element.getText();

			if (url == null || url.isEmpty()) {
				System.out.println("URL is empty or not configured");
			} else {
				int responseCode = Utilities.getURLStatus(url);
				if (responseCode != 200) {
					System.out.println(link_text + " (" + url + ") --> " + responseCode);
					brokenLinks.add(element);
				}
			}
		}
		System.out.println(brokenLinks);
		Assert.assertTrue(brokenLinks.size() == 0, "There are brokenlinks: " + brokenLinks);
	}

}
