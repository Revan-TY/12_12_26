package com.demowebshop.qa.base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.demowebshop.qa.browsermanager.BrowserManager;
import com.demowebshop.qa.pagelayers.HomePage;
import com.demowebshop.qa.pagelayers.RegisterPage;
import com.demowebshop.qa.utilities.PropertyUtility;

public class BaseTest {
	protected WebDriver driver;
	protected HomePage home;
	protected RegisterPage rp;

	@Parameters("browser")
	@BeforeMethod
	public void setUp(@Optional String browser) throws IOException {
		if (browser == null) {
			browser = PropertyUtility.getProperty("browser");		}
		driver = BrowserManager.initBrowser(browser, Boolean.parseBoolean(PropertyUtility.getProperty("headless")),
				Boolean.parseBoolean(PropertyUtility.getProperty("incognito")));
		driver.get(PropertyUtility.getProperty("testUrl"));
		home = new HomePage(driver);
		rp = new RegisterPage(driver);
	}

	@AfterMethod
	public void tearDown() {
		BrowserManager.removeDriver();
	}

}
