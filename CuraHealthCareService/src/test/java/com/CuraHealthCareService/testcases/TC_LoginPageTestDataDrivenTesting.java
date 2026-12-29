package com.CuraHealthCareService.testcases;

import org.testng.Assert;
import org.testng.annotations.*;

import com.CuraHealthCareService.pageobject.LoginPage;
import com.CuraHealthCareService.pageobject.MakeAppointmentPage;
import com.CuraHealthCareService.utilities.ReadExcelFile;

public class TC_LoginPageTestDataDrivenTesting extends BaseClass {

	// TS_02
	@Test(dataProvider = "LoginDataProvider")
	public void verifyLogin_MakeAppointmentBtn(String Username, String Password) {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.clickMakeAppointmentBtn();
		logger.info("Make Appointment Button Clicked");
		loginPage.enterUsername(Username);
		logger.info("Username Entered");
		loginPage.enterPassword(Password);
		logger.info("Password Entered");
		loginPage.clickLoginBtn();

		boolean validUser = Username.equals("John Doe") && Password.equals("ThisIsNotAPassword");
		if (validUser) {
			MakeAppointmentPage makeappntmnt = new MakeAppointmentPage(driver);
			Assert.assertTrue(makeappntmnt.isFormDisplayed(), "Valid user could not log in");
			loginPage.clickHamburgerIcon();
			makeappntmnt.clickLogoutLink();
		} else {
			Assert.assertTrue(loginPage.isLoginErrorShown(), "No error for wrong credentials");
		}
	}

	@DataProvider(name = "LoginDataProvider")
	public String[][] LoginDataProvider() {
		String fileName = System.getProperty("user.dir") + "/TestData/CuraHealthCareService Test Plan.xlsx";

		int ttlRows = ReadExcelFile.getRowCount(fileName, "TestData");
		int ttlColumns = ReadExcelFile.getColCount(fileName, "TestData");

		System.out.println("[DataProvider] Total Rows: " + ttlRows);
		System.out.println("[DataProvider] Total Columns: " + ttlColumns);

		if (ttlRows <= 1 || ttlColumns < 2) {
			throw new RuntimeException(
					"[DataProvider] Excel sheet 'TestData' must have at least 2 columns and more than 1 row (including header). Rows: "
							+ ttlRows + ", Columns: " + ttlColumns);
		}

		String data[][] = new String[ttlRows - 1][ttlColumns];

		for (int i = 1; i < ttlRows; i++) {
			for (int j = 0; j < ttlColumns; j++) {
				data[i - 1][j] = ReadExcelFile.getCellValue(fileName, "TestData", i, j);
			}
		}

		// Debug print the data
		System.out.println("[DataProvider] Data array:");
		for (int i = 0; i < data.length; i++) {
			System.out.print("Row " + i + ": ");
			for (int j = 0; j < data[i].length; j++) {
				System.out.print(data[i][j] + " ");
			}
			System.out.println();
		}

		return data;
	}
}