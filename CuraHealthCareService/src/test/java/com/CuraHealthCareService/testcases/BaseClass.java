package com.CuraHealthCareService.testcases;

import java.time.Duration;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.*;
import org.apache.logging.log4j.LogManager;
import com.CuraHealthCareService.utilities.ReadConfig;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	ReadConfig readConfig = new ReadConfig();
	String url = readConfig.getBaseUrl();
	String browser = readConfig.getBrowser();

	public static WebDriver driver;
	public static Logger logger;

	@BeforeMethod(alwaysRun = true)
	public void setup() {

		// Jenkins passes -Dheadless=true; local runs still show the browser
		boolean headless = Boolean.getBoolean("headless");

		switch (browser.toLowerCase()) {
			case "chrome":
				WebDriverManager.chromedriver().setup();
				ChromeOptions chromeOptions = new ChromeOptions();
				if (headless) {
					chromeOptions.addArguments("--headless=new");
				}
				driver = new ChromeDriver(chromeOptions);
				break;

			case "msedge":
				WebDriverManager.edgedriver().setup();
				EdgeOptions edgeOptions = new EdgeOptions();
				if (headless) {
					edgeOptions.addArguments("--headless=new");
				}
				driver = new EdgeDriver(edgeOptions);
				break;

			case "firefox":
				WebDriverManager.firefoxdriver().setup();
				FirefoxOptions firefoxOptions = new FirefoxOptions();
				if (headless) {
					firefoxOptions.addArguments("-headless");
				}
				driver = new FirefoxDriver(firefoxOptions);
				break;

			default:
				throw new RuntimeException("Unsupported browser: " + browser);
		}
		// same window size in headless and normal runs
		driver.manage().window().setSize(new Dimension(1366, 900));
		// implicit wait for 10 seconds
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Logging
		logger = LogManager.getLogger("CuraHealthCareService");

		driver.get(url);
		logger.info("Home Page Loaded Succcessfully");
	}

	@AfterMethod(alwaysRun = true)
	// Tear down method to close driver
	public void tearDown() {
		driver.quit();
	}
}
