package com.flipkart.pages;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.flipkart.base.TestBase;

public class SearchResultPage extends TestBase {
	By selectlaptop = By.xpath(
			"//a[contains(@href,'nokia-105-classic-single-sim-keypad-phone-without-charger/p/itmfdb404ec1d0f4') and @target='_blank']");

	public boolean validateSelect() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(15));
			WebElement firstProduct = wait.until(ExpectedConditions.elementToBeClickable(selectlaptop));
			String originalWindow = driver.getWindowHandle();
			firstProduct.click();

			Set<String> windows = driver.getWindowHandles();
			for (String window : windows) {
				if (!window.equals(originalWindow)) {
					driver.switchTo().window(window);
					break;
				}
			}

			wait.until(ExpectedConditions.urlContains("/p/"));
			return driver.getCurrentUrl().contains("/p/")
					&& !driver.getTitle().isBlank();
		} catch (TimeoutException e) {
			captureScreenshot("select product failure");
			return false;
		}
	}
}
