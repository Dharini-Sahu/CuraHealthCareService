package com.CuraHealthCareService.testcases;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import com.CuraHealthCareService.utilities.ReadConfig;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	ReadConfig readConfig = new ReadConfig();
	String url = readConfig.getBaseUrl();
	String browser = readConfig.getBrowser();

	public static WebDriver driver;
	public static Logger logger;

	@BeforeClass
	public void setup() {

		switch (browser.toLowerCase()) {
		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			break;

		case "msedge":
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			break;

		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			break;

		default:
			driver = null;
			break;
		}
		// implicit wait for 10 seconds
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Logging
		logger = LogManager.getLogger("CuraHealthCareService");
		
		driver.get(url);
		logger.info("Home Page Loaded Succcessfully");
	}

	@AfterClass
	// Tear down method to close driver
	public void tearDown() {
		driver.quit();
	}

	public void captureScreenshot(WebDriver driver, String testName) throws IOException {
		// Step1 : Convert webdriver object to Take Screenshot interface
		TakesScreenshot screenshot = ((TakesScreenshot) driver);

		// Step2 : Call getScreenshotAs method to create image file
		File src = screenshot.getScreenshotAs(OutputType.FILE);

		File dest = new File(System.getProperty("user.dir") + "\\Screenshots\\" + testName + ".png");

		// Step 3 : Copy image file to destination
		FileUtils.copyFile(src, dest);
	}
	
	/*@AfterMethod
	public void takeScreenshotOnFailure(org.testng.ITestResult result) {
		if (result.getStatus() == org.testng.ITestResult.FAILURE) {
			try {
				captureScreenshot(driver, result.getName());
				logger.info("Screenshot captured for failed test: " + result.getName());
			} catch (Exception e) {
				logger.error("Failed to capture screenshot for test: " + result.getName(), e);
			}
		}
	}*/
}