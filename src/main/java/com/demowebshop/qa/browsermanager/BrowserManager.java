package com.demowebshop.qa.browsermanager;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class BrowserManager {
	private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<WebDriver>();

	public static WebDriver getDriver() {
		return tlDriver.get();
	}

	public static WebDriver initBrowser(String browser, boolean headless, boolean incognito)// chrome,firefox,edge
	{
		FirefoxOptions fOptions;
		switch (browser.toLowerCase()) {
		case "chrome":
			ChromeOptions cOptions = BrowserOptions.getChromeOptions(headless, incognito);
			tlDriver.set(new ChromeDriver(cOptions));
			break;
		case "firefox":
			fOptions = BrowserOptions.getFirefoxOptions(headless, incognito);
			tlDriver.set(new FirefoxDriver(fOptions));
			break;
		case "edge":
			EdgeOptions eOptions = BrowserOptions.getEdgeOptions(headless, incognito);
			tlDriver.set(new EdgeDriver(eOptions));
			break;
		default:
			System.out.println("Provide valid Browser");
		}
		WebDriver driver = getDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
	}

	public static void removeDriver() {
		getDriver().quit();
		tlDriver.remove();
	}
}
