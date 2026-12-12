package com.demowebshop.qa.pagelayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.demowebshop.qa.utilities.WaitUtility;

public class Checkoutpage extends BasePage {

	private By billingNewAddress_Country_Dd = By.id("BillingNewAddress_CountryId");
	private By billingNewAddress_City_Tf = By.id("BillingNewAddress_City");
	private By billingNewAddress_Address1_Tf = By.id("BillingNewAddress_Address1");
	private By billingNewAddress_ZipPostalCode_Tf = By.id("BillingNewAddress_ZipPostalCode");
	private By billingNewAddress_PhoneNumber_Tf = By.id("BillingNewAddress_PhoneNumber");
	private By billingNewAddress_City_Continue = By.xpath("//input[@onclick='Billing.save()']");
	private By shippingAddress_Continue = By.xpath("//input[@onclick='Shipping.save()']");
	private By shippingMethod_Continue = By.xpath("//input[@onclick='ShippingMethod.save()']");
	private By paymentMethod_Continue = By.xpath("//input[@onclick='PaymentMethod.save()']");
	private By paymentInformation_Continue = By.xpath("//input[@onclick='PaymentInfo.save()']");
	private By confirmOrder_Btn = By.xpath("//input[@value='Confirm']");

	public Checkoutpage(WebDriver driver) {
		super(driver);
	}

	public void enterBillingNewAddress(String city, String address1, String zipCode, String phoneNumber) {
//		WaitUtility.checkElemenetIsVisible(driver, billingNewAddress_Country_Dd);
		WaitUtility.checkElemenetIsVisible(driver, billingNewAddress_City_Tf).sendKeys(city);
		driver.findElement(billingNewAddress_Address1_Tf).sendKeys(address1);
		driver.findElement(billingNewAddress_ZipPostalCode_Tf).sendKeys(zipCode);
		driver.findElement(billingNewAddress_PhoneNumber_Tf).sendKeys(phoneNumber);
		WaitUtility.checkElemenetIsVisible(driver, billingNewAddress_City_Continue).click();

	}

	public void clickOnShippingAddressContinue() {
		WaitUtility.checkElemenetIsVisible(driver, shippingAddress_Continue).click();
	}

	public void clickOnShippingMethodContinue() {
		WaitUtility.checkElemenetIsVisible(driver, shippingMethod_Continue).click();
	}

	public void clickOnPaymentMethodContinue() {
		WaitUtility.checkElemenetIsVisible(driver, paymentMethod_Continue).click();
	}

	public void clickOnPaymentInformationContinue() {
		WaitUtility.checkElemenetIsVisible(driver, paymentInformation_Continue).click();
	}

	public void clickOnConfirmOrder() {
		WaitUtility.checkElemenetIsVisible(driver, confirmOrder_Btn).click();
	}
}
