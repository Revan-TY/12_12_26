package com.demowebshop.qa.pagelayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.demowebshop.qa.utilities.WaitUtility;

public class ProductsPage extends BasePage {

	private By bookHeader = By.xpath("(//ul[@class='top-menu']/li/a)[1]");
	private By firstBook = By.xpath("(//input[@value='Add to cart'])[1]");

	public ProductsPage(WebDriver driver) {
		super(driver);
	}

	public void clickOnBooks() {
		WaitUtility.checkElemenetIsVisible(driver, bookHeader).click();
	}

	public void addFirstBookToCart() {
		WaitUtility.checkElemenetIsVisible(driver, firstBook).click();
	}
}
