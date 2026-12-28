package com.flipkart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.flipkart.base.TestBase;

public class LoginPage extends TestBase {
	By phoneInput = By.xpath("//input[@type='tel']");

	public boolean validateLogin(String uName, String pwd) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
			if (!driver.getCurrentUrl().contains("/login")) {
				driver.get("https://www.flipkart.com/login?ret=/");
			}

			WebElement phone = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneInput));
			phone.clear();
			phone.sendKeys(uName);
			return phone.isDisplayed();
		} catch (TimeoutException | NoSuchElementException e) {
			captureScreenshot("Login Failure");
			return false;
		}
	}
}
