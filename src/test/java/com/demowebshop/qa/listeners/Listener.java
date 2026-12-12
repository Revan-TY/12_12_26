package com.demowebshop.qa.listeners;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.demowebshop.qa.browsermanager.BrowserManager;
import com.demowebshop.qa.utilities.ScreenshotUtility;

public class Listener implements ITestListener {

	public void onStart(ITestContext context) {
		System.out.println("===[ EXECUTION STARTED ]====");
	}

	public void onTestStart(ITestResult result) {
		System.out.println("===[ TEST CASE EXECUTION STARTED FOR " + result.getName() + " ]===");
	}

	public void onTestSuccess(ITestResult result) {
		System.out.println("===[ TEST CASE PASSED FOR " + result.getName() + "  ]===");
	}

	public void onTestFailure(ITestResult result) {
		System.out.println("===[ TEST CASE FAILED FOR " + result.getName() + " ]===");
		try {
			ScreenshotUtility.captureScreenshot(BrowserManager.getDriver(), result.getName());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void onTestSkipped(ITestResult result) {
		System.out.println("===[ TEST CASE SKIPPED " + result.getName() + " ]===");
	}

	public void onFinish(ITestContext context) {
		System.out.println("===[ EXECUTION FINISHED ]====");

	}

}
