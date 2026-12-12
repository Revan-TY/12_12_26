package com.demowebshop.qa.utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtility {

	private static int TIME = 10;

	public static WebDriverWait getWebdriverWait(WebDriver driver) {
		return new WebDriverWait(driver, Duration.ofSeconds(TIME));
	}

	public static WebElement checkElemenetIsVisible(WebDriver driver, By locater) {
		return getWebdriverWait(driver).until(ExpectedConditions.visibilityOfElementLocated(locater));
	}

	public static void checkUrlContains(WebDriver driver, String url) {
		getWebdriverWait(driver).until(ExpectedConditions.urlContains(url));
	}

}
