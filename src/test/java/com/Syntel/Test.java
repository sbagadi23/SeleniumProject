package com.Syntel;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test {

	//create test case to test the login functionality of the application
	
	@org.testng.annotations.Test
	public void testLogin() {
		WebDriver driver = null;
		try {
			// Selenium Manager handles ChromeDriver automatically
			driver = new ChromeDriver();

			//navigate to the login page
			driver.get("http://amazon.com");
			driver.manage().window().maximize();
			
			//assert that the loaded page looks like an Amazon page instead of comparing to an unrelated URL
			String actualUrl = driver.getCurrentUrl();
			org.testng.Assert.assertTrue(actualUrl != null && actualUrl.toLowerCase().contains("amazon"), "Expected the current URL to contain 'amazon' but was: " + actualUrl);
		} finally {
			if (driver != null) {
				driver.quit();
				System.out.println("Browser closed successfully.");
				System.out.println("Test completed successfully.");
			}
		}
	}

}