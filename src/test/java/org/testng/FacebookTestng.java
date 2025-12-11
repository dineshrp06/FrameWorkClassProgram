package org.testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import framework.com.BaseClass;
import pom.com.FacebookLogin;

public class FacebookTestng extends BaseClass {

	@BeforeClass
	public void browserlaunch() {

		BrowserLaunch();
		maximzeWindow();
		launchUrl("https://www.facebook.com/");
		System.out.println(getCurentUrl());
		Assert.assertTrue(getCurentUrl().contains("facebook"));
		Assert.assertEquals(getCurentUrl(),"https://www.facebook.com/","verify");
	}

	@Test
	public void submit() {

		FacebookLogin fb = new FacebookLogin();
		fb.facebooksingin("dinesh");
		fb.fb("dinesh06");
	}

	@AfterMethod
	public void afterMethod() {

		System.out.println("test completed");
		
	}

	@AfterClass
	public void endSuite() {

		quitBrowser();
	}

}
