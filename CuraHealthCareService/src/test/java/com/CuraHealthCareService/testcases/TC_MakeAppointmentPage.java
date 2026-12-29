package com.CuraHealthCareService.testcases;


import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.CuraHealthCareService.pageobject.LoginPage;
import com.CuraHealthCareService.pageobject.MakeAppointmentPage;

public class TC_MakeAppointmentPage extends BaseClass {

	// TS_03
	@Test(enabled=true)
	public void verifyLogin_HamburgerIconMakeAppointment() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.clickHamburgerIcon();
		logger.info("Hamburger Icon Clicked");
		loginPage.clickLoginLink();
		logger.info("Login link clicked from Hamburger menu");
		loginPage.enterUsername("John Doe");
		logger.info("Username Entered");
		loginPage.enterPassword("ThisIsNotAPassword");
		logger.info("Password Entered");
		loginPage.clickLoginBtn();

		MakeAppointmentPage makeappntmnt = new MakeAppointmentPage(driver);
		Assert.assertTrue(makeappntmnt.isFormDisplayed(), "Login failed");

		makeappntmnt.selectTokyo();
		makeappntmnt.clickMedicareRadioBtn();
		makeappntmnt.selectTomorrowDate();
		makeappntmnt.enterComment("Booked appointment for tomorrow.");
		makeappntmnt.clickBookAppointmentBtn();
		new WebDriverWait(driver, Duration.ofSeconds(10))
				.withMessage("Appointment not booked")
				.until(ExpectedConditions.urlContains("#summary"));
		//Assert.assertTrue(driver.getCurrentUrl().contains("#summary"), "Appointment not booked");
		logger.info("Appointment booked");
	}
}
