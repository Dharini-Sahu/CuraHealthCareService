package com.CuraHealthCareService.pageobject;

import java.time.LocalDate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class MakeAppointmentPage {
	WebDriver ldriver;

	public MakeAppointmentPage(WebDriver rdriver) {
		ldriver = rdriver;
		PageFactory.initElements(rdriver, this);
	}
	// Identify WebElements in MakeAppointmentPage
	/*
	 * Hamburger icon - Home - History - Profile - Log out Make Appointment button
	 * Facility drop-down Apply for hospital readmission checkbox Medicare radio
	 * button Medicaid radio button None radio button Visit date Comment box Book
	 * Appointment button
	 */

	@FindBy(id = "combo_facility")
	WebElement FacilityDropdown;

	public void selectTokyo() {
		// FacilityDropdown.selectByVisibleText("");
		Select obj = new Select(FacilityDropdown);
		obj.selectByVisibleText("Tokyo CURA Healthcare Center");
	}

	public void selectHongkong() {
		Select obj2 = new Select(FacilityDropdown);
		obj2.selectByVisibleText("Hongkong CURA Healthcare Center");
	}

	public void selectSeoul() {
		Select obj2 = new Select(FacilityDropdown);
		obj2.selectByVisibleText("Seoul CURA Healthcare Center");
	}

	@FindBy(id = "chk_hospotal_readmission")
	WebElement ReadmissionCheckbox;

	public void clickReadmissionCheckbox() {
		ReadmissionCheckbox.click();
	}

	@FindBy(id = "radio_program_medicare")
	WebElement MedicareRadioBtn;

	public void clickMedicareRadioBtn() {
		MedicareRadioBtn.click();
	}

	@FindBy(id = "radio_program_medicaid")
	WebElement MedicaidRadioBtn;

	public void clickMedicaidRadioBtn() {
		MedicaidRadioBtn.click();
	}

	@FindBy(id = "radio_program_none")
	WebElement NoneRadioBtn;

	public void clickNoneRadioBtn() {
		NoneRadioBtn.click();
	}

	// Select date : Copied from chatgpt
	@FindBy(id = "txt_visit_date")
	WebElement InputDate;

	public void clickDateField() {
		InputDate.click();
	}

	@FindBy(className = "datepicker-days")
	WebElement Calendar;

	public void selectTomorrowDate() {
		LocalDate tomorrow = LocalDate.now().plusDays(1);
		int day = tomorrow.getDayOfMonth();

		WebElement dateCell = Calendar.findElement(
				By.xpath("//td[not(contains(@class,'old')) and not(contains(@class,'new')) and text()='" + day + "']"));
		dateCell.click();
	}

	public String getSelectedDate() {
		return InputDate.getAttribute("value");
	}

	@FindBy(id = "txt_comment")
	WebElement CommentBox;

	public void enterComment(String cmt) {
		CommentBox.sendKeys(cmt);
	}

	@FindBy(id = "btn-book-appointment")
	WebElement BookAppointmentBtn;

	public void clickBookAppointmentBtn() {
		BookAppointmentBtn.click();
	}
	
	@FindBy(linkText="History")
	WebElement HistoryLink;
	
	public void clickHistoryLink() {
		HistoryLink.click();
	}
	
	@FindBy(linkText="Profile")
	WebElement ProfileLink;
	
	public void clickProfileLink() {
		ProfileLink.click();
	}
	
	@FindBy(linkText="Logout")
	WebElement LogoutLink;
	
	public void clickLogoutLink() {
		LogoutLink.click();
	}
}
