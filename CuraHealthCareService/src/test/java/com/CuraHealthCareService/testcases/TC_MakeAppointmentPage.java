package com.CuraHealthCareService.testcases;

import java.time.Duration;

import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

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
		logger.info("Login Successful");
		
		//accept alert
		try {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    wait.until(ExpectedConditions.alertIsPresent());
		    driver.switchTo().alert().accept();
		    logger.info("Alert accepted.");
		} catch (Exception e) {
		    logger.info("No alert popped up. Continue ....");
		}

		/*MakeAppointmentPage makeappntmnt = new MakeAppointmentPage(driver);

		makeappntmnt.selectTokyo();
		logger.info("Tokyo selected");
		makeappntmnt.clickMedicareRadioBtn();
		logger.info("Medicare Radio button selected");
		makeappntmnt.clickDateField();
		logger.info("Date clicked");
		makeappntmnt.selectTomorrowDate();
		logger.info("Date selected");
		makeappntmnt.enterComment("Booked appointment for tomorrow.");
		logger.info("Comment entered");
		makeappntmnt.clickBookAppointmentBtn();
		logger.info("Clickedd Book Appointment button");*/
	}
}
