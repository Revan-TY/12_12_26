package com.demowebshop.qa.pagelayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.demowebshop.qa.utilities.WaitUtility;

public class ShoppingcartPage extends BasePage {

	private By countryDropdown = By.id("CountryId");
	private By termsofservice_Cb = By.id("termsofservice");
	private By checkoutBtn = By.id("checkout");

	public ShoppingcartPage(WebDriver driver) {
		super(driver);
	}

	public void checkOutProduct() {
//		WaitUtility.checkElemenetIsVisible(driver, countryDropdown);
		WaitUtility.checkElemenetIsVisible(driver, termsofservice_Cb).click();
		WaitUtility.checkElemenetIsVisible(driver, checkoutBtn).click();

	}

}
