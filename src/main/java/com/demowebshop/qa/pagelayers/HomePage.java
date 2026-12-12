package com.demowebshop.qa.pagelayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.demowebshop.qa.utilities.WaitUtility;

public class HomePage extends BasePage {

	private By registerLink = By.xpath("//a[.='Register']");
	private By shoppingCartlink = By.xpath("//a[.='Shopping cart']");

	public HomePage(WebDriver driver) {
		super(driver);

	}

	public void clickOnRegister() {
		WaitUtility.checkElemenetIsVisible(driver, registerLink).click();
	}

	public void clickOnShoppingCart() {
		WaitUtility.checkElemenetIsVisible(driver, shoppingCartlink).click();
	}
}
