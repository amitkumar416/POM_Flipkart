package com.flipkart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.flipkart.base.TestBase;

public class SearchProduct extends TestBase {
	By textspace = By.xpath("//input[@name='q' and not(@readonly)]");
	By productLinks = By.xpath("//a[contains(@href,'/p/')]");

	public boolean validateSearch(String product) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(15));
			WebElement search = wait.until(ExpectedConditions.elementToBeClickable(textspace));
			search.clear();
			search.sendKeys(product);
			search.sendKeys(Keys.ENTER);
			wait.until(ExpectedConditions.visibilityOfElementLocated(productLinks));
			return driver.getCurrentUrl().contains("search?q=" + product);
		} catch (RuntimeException e) {
			captureScreenshot("search Failure");
			return false;
		}
	}
}
