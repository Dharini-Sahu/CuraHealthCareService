package com.CuraHealthCareService.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AppointmentConfirmationPage {

	WebDriver ldriver;

	public AppointmentConfirmationPage(WebDriver rdriver) {
		ldriver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	@FindBy(id = "menu-toggle")
	WebElement HamburgerIcon;

	public void clickHamburgerIcon() {
		HamburgerIcon.click();
	}

	@FindBy(linkText = "Home")
	WebElement HomeLink;

	public void clickHomeLink() {
		HomeLink.click();
	}

	@FindBy(linkText = "History")
	WebElement HistoryLink;

	public void clickHistoryLink() {
		HistoryLink.click();
	}

	@FindBy(linkText = "Profile")
	WebElement ProfileLink;

	public void clickProfileLink() {
		ProfileLink.click();
	}

	@FindBy(linkText = "Logout")
	WebElement LogoutLink;

	public void clickLogoutLink() {
		LogoutLink.click();
	}

	@FindBy(linkText = "Go to Homepage")
	WebElement GotoHomepageBtn;

	public void clickGotoHomepageBtn() {
		GotoHomepageBtn.click();
	}

	@FindBy(linkText = "Make Appointment")
	WebElement MakeAppointmentbtn;

	public void clickMakeAppointmentbtn() {
		MakeAppointmentbtn.click();
	}
}
