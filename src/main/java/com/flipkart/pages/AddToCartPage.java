package com.flipkart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.flipkart.base.TestBase;

public class AddToCartPage extends TestBase {
	By addToCart = By.xpath("//div[@actiontype='CART_ADD']");
	By goToCart = By.xpath("//div[@actiontype='CART_ADD' and contains(normalize-space(.),'Go to cart')]");

	public boolean validateAddToCart() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(15));
			for (int attempt = 0; attempt < 3; attempt++) {
				try {
					wait.until(ExpectedConditions.elementToBeClickable(addToCart)).click();
					break;
				} catch (StaleElementReferenceException e) {
					if (attempt == 2) {
						throw e;
					}
				}
			}
			wait.until(ExpectedConditions.visibilityOfElementLocated(goToCart));
			return driver.findElement(goToCart).isDisplayed();
		} catch (TimeoutException | StaleElementReferenceException e) {
			captureScreenshot("add to cart failure");
			return false;
		}
	}
}
