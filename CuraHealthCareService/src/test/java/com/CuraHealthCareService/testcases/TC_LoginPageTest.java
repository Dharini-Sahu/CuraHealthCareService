package com.CuraHealthCareService.testcases;

import org.testng.Assert;
import org.testng.annotations.*;

import com.CuraHealthCareService.pageobject.LoginPage;
import com.CuraHealthCareService.pageobject.MakeAppointmentPage;

public class TC_LoginPageTest extends BaseClass {

	// TS_02
	@Test
	public void verifyLogin_MakeAppointmentBtn() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.clickMakeAppointmentBtn();
		logger.info("Make Appointment Button Clicked");
		loginPage.enterUsername("John Doe");
		logger.info("Username Entered");
		loginPage.enterPassword("ThisIsNotAPassword");
		logger.info("Password Entered");
		loginPage.clickLoginBtn();
		Assert.assertTrue(new MakeAppointmentPage(driver).isFormDisplayed(), "Login failed");
		logger.info("Login Successful");
	}
}
