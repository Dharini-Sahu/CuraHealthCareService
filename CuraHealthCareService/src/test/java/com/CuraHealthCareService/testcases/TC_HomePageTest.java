package com.CuraHealthCareService.testcases;

import org.testng.annotations.Test;

import org.testng.Assert;

public class TC_HomePageTest extends BaseClass {

	@Test
	public void verifyHomePgload() {
		
		System.out.println("Title : " + driver.getTitle());
		Assert.assertEquals(driver.getTitle(), "CURA Healthcare Service");
		logger.info("Title fetched.");
	}
}
