package org.testng;


import org.testng.annotations.Test;

import framework.com.BaseClass;
import pom.com.PracticeLogin;

public class GmailLoginTest extends BaseClass {
     
	@Test(dataProvider = "Authetication",dataProviderClass = DataProviderTest.class)
	public void setUp(String usename, String password) {

		BrowserLaunch();
		maximzeWindow();
		launchUrl("https://practicetestautomation.com/practice-test-login/");

		PracticeLogin pg = new PracticeLogin();
		pg.PracticeLoginpage(usename, password);

	}
}