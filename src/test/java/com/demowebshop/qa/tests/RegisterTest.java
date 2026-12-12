package com.demowebshop.qa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.demowebshop.qa.base.BaseTest;
import com.demowebshop.qa.datahandling.ReadExcel;

public class RegisterTest extends BaseTest {

	@Test(enabled = false)
	public void verifyRegisterHeader() {
		home.clickOnRegister();
		String header = rp.getRegisterHeader();
		Assert.assertEquals(header, "Register");
	}

	@Test(enabled = false)
	public void verifyValidRegister() {
		home.clickOnRegister();
		rp.doRegister("male", "admin", "test", "adminnh890896@gmail.com", "Admin@123", "Admin@123");
		String msg = rp.getRegisterSuccessMessage();
		Assert.assertEquals(msg, "Your registration completed");
		System.out.println(msg);

	}

	@Test(dataProvider = "registerdata", dataProviderClass = ReadExcel.class)
	public void verifyValidRegisterUsingExcelData(String gender, String firstname, String lastname, String email,
			String password, String confirmPassword) {
		home.clickOnRegister();
		rp.doRegister(gender, firstname, lastname, email, password, confirmPassword);
		String msg = rp.getRegisterSuccessMessage();
		Assert.assertEquals(msg, "Your registration completed");
		System.out.println(msg);

	}

}
