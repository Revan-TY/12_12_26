package com.demowebshop.qa.utilities;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtility {

	public static void captureScreenshot(WebDriver driver, String testMethod) throws IOException {

		File temp = ((TakesScreenshot) driver)
				.getScreenshotAs(OutputType.FILE);
		File perm = new File(
	"./src/test/resources/failedScreenshots/" + testMethod + DateUtility.getCurrentDate() + ".png");
		FileHandler.copy(temp, perm);
	}

}
