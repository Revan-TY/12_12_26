package com.demowebshop.qa.browsermanager;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public class BrowserOptions {
	public static ChromeOptions getChromeOptions(boolean headless, boolean incognito) {
		ChromeOptions optns = new ChromeOptions();
		if (headless == true) {
			optns.addArguments("--headless");
		}
		if (incognito == true) {
			optns.addArguments("--incognito");
		}
		return optns;
	}
	public static FirefoxOptions getFirefoxOptions(boolean headless, boolean incognito) {
		FirefoxOptions optns = new FirefoxOptions();
		if (headless == true) {
			optns.addArguments("--headless");
		}
		if (incognito == true) {
			optns.addArguments("--incognito");

		}
		return optns;
	}
	public static EdgeOptions getEdgeOptions(boolean headless, boolean incognito) {
		EdgeOptions optns = new EdgeOptions();
		if (headless == true) {
			optns.addArguments("--headless");
		}
		if (incognito == true) {
			optns.addArguments("--incognito");

		}
		return optns;
	}
}
