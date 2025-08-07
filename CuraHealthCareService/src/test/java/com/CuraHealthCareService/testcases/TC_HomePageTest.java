package com.CuraHealthCareService.testcases;

import org.testng.annotations.Test;

import junit.framework.Assert;

public class TC_HomePageTest extends BaseClass {

	@Test
	public void verifyHomePgload() {
		
		System.out.println("Title : " + driver.getTitle());
		Assert.assertEquals("CURA Healthcare Service", driver.getTitle());
		logger.info("Title fetched.");
	}
}
