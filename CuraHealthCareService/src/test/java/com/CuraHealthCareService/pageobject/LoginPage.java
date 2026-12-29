package com.CuraHealthCareService.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver ldriver;

	public LoginPage(WebDriver rdriver) {
		ldriver = rdriver;
		PageFactory.initElements(rdriver, this);
	}

	// identify WebElement in LoginPage
	/*
	 * Hamburger icon - Home - Login Make Appointment Username Password Login
	 */

	// Hamburger icon
	@FindBy(xpath = "//a[@id='menu-toggle']")
	WebElement HamburgerIcon;

	public void clickHamburgerIcon() {
		HamburgerIcon.click();
	}

	@FindBy(xpath = "//a[@id='btn-make-appointment']")
	WebElement MakeAppointmentBtn;

	public void clickMakeAppointmentBtn() {
		MakeAppointmentBtn.click();
	}

	@FindBy(linkText = "Home")
	WebElement HomeLink;

	public void clickHomeLink() {
		HomeLink.click();
	}

	@FindBy(linkText = "Login")
	WebElement LoginLink;

	public void clickLoginLink() {
		LoginLink.click();
	}

	@FindBy(xpath = "//input[@name='username']")
	WebElement Username;

	public void enterUsername(String Uname) {
		Username.sendKeys(Uname);
	}

	@FindBy(xpath = "//input[@id='txt-password']")
	WebElement Password;

	public void enterPassword(String pwd) {
		Password.sendKeys(pwd);
	}

	@FindBy(xpath = "//button[@id='btn-login']")
	WebElement LoginBtn;

	public boolean isLoginErrorShown() {
		return !ldriver.findElements(By.cssSelector("p.text-danger")).isEmpty();
	}

	public void clickLoginBtn() {
		LoginBtn.click();
	}

}
