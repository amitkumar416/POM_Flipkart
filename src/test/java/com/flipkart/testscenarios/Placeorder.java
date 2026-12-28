package com.flipkart.testscenarios;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.flipkart.base.TestBase;
import com.flipkart.pages.AddToCartPage;
import com.flipkart.pages.SearchProduct;
import com.flipkart.pages.SearchResultPage;

public class Placeorder extends TestBase {
	@BeforeClass
	public void setUp() {
		launchBrowser();
		navigateToURL();
	}

	@AfterClass
	public void tearDown() {
		driver.quit();
	}

	@Test(priority = 1)
	public void searchProductTest() {
		SearchProduct search = new SearchProduct();

		boolean actResult1 = search.validateSearch("mobile");
		Assert.assertTrue(actResult1);

	}
	
	@Test(priority = 2)
	public void selectProductTest() {
		SearchResultPage selectfirst = new SearchResultPage();

		boolean actResult2 = selectfirst.validateSelect();
		Assert.assertTrue(actResult2);
	}

	@Test(priority = 3)
	public void addToCartTest() {
		AddToCartPage addToCart = new AddToCartPage();

		boolean actResult3 = addToCart.validateAddToCart();
		Assert.assertTrue(actResult3);
	}
}
