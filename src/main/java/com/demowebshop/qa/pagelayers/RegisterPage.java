package com.demowebshop.qa.pagelayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.demowebshop.qa.utilities.WaitUtility;

public class RegisterPage extends BasePage {

	private By genderMale = By.id("gender-male");
	private By genderFemale = By.id("gender-female");
	private By firstNameTf = By.id("FirstName");
	private By lastNameTf = By.id("LastName");
	private By emailTf = By.id("Email");
	private By passwordTf = By.id("Password");
	private By confirmPasswordTf = By.id("ConfirmPassword");
	private By registerButton = By.id("register-button");
	private By registerHeader = By.xpath("//div[@class='page-title']/h1");
	private By registerSuccessMsg = By.xpath("//div[@class='result']");

	public RegisterPage(WebDriver driver) {
		super(driver);
	}

	public void doRegister(String gender, String firstName, String lastName, String email, String password,
			String confirmPassword) {
		if (gender.equalsIgnoreCase("male")) {
			WaitUtility.checkElemenetIsVisible(driver, genderMale).click();
		} else if (gender.equalsIgnoreCase("female")) {
			WaitUtility.checkElemenetIsVisible(driver, genderFemale).click();
		}
		driver.findElement(firstNameTf).sendKeys(firstName);
		driver.findElement(lastNameTf).sendKeys(lastName);
		driver.findElement(emailTf).sendKeys(email);
		driver.findElement(passwordTf).sendKeys(password);
		driver.findElement(confirmPasswordTf).sendKeys(confirmPassword);
		WaitUtility.checkElemenetIsVisible(driver, registerButton).click();

	}

	public String getRegisterHeader() {
		return WaitUtility.checkElemenetIsVisible(driver, registerHeader).getText();
	}

	public String getRegisterSuccessMessage() {
		return WaitUtility.checkElemenetIsVisible(driver, registerSuccessMsg).getText();
	}
}
