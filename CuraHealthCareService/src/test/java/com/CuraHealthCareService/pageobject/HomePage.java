package com.CuraHealthCareService.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	// Create object of webdriver
	WebDriver ldriver;

	// create a constructor
	public HomePage(WebDriver rdriver) {
		ldriver = rdriver;

		PageFactory.initElements(rdriver, this);
	}

	// Identify WebElements in HomePage

	// Make Appointment button
	@FindBy(linkText = "Make Appointment")
	WebElement MakeAppointmentBtn;

	// Identify Action on Make Appointment button
	public void clickMakeAppointmentBtn() {
		MakeAppointmentBtn.click();
	}

	// Hamburger icon
	@FindBy(id = "menu-toggle")
	WebElement HamburgerIcon;

	// Identify Action on Hamburger Icon
	public void clickHamburgerIcon() {
		HamburgerIcon.click();
	}

	// Home hyperlink , Login
	@FindBy(linkText = "Home")
	WebElement HomeLink;

	// Identify Action on Hamburger Icon
	public void clickHome() {
		HomeLink.click();
	}

	// Login Hyperlink
	@FindBy(linkText = "Login")
	WebElement LoginLink;

	// Identify Action on Hamburger Icon
	public void clickLogin() {
		LoginLink.click();
	}
}
