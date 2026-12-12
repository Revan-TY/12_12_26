package com.demowebshop.qa.pagelayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.demowebshop.qa.utilities.WaitUtility;

public class ThankYouPage extends BasePage {

	private By successMsg = By.xpath("//div[@class='title']/strong");
	private By continueBtn = By.xpath("//input[@value='Continue']");

	public ThankYouPage(WebDriver driver) {
		super(driver);
	}

	public String getSuccessMessage() {
		return WaitUtility.checkElemenetIsVisible(driver, successMsg).getText();
	}

	public void clickOnContinue() {
		WaitUtility.checkElemenetIsVisible(driver, continueBtn).click();
	}
}
