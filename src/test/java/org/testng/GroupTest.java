package org.testng;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import framework.com.BaseClass;
import pom.com.FacebookLogin;

public class GroupTest extends BaseClass{
	
	@BeforeClass
	public void setUp() {
		
		BrowserLaunch();
		maximzeWindow();
		launchUrl("https://www.facebook.com/");
		
	}
	@Test(groups = "email")
	public void emailGroupTest() {
		
		FacebookLogin fb = new FacebookLogin();
		fb.facebooksingin("dinesh");
		
		
	}
	
	@Test(groups = "password")
	public void passwordGroupTest() {
		
		FacebookLogin fb = new FacebookLogin();
		fb.fb("dineshrp06");
		
	}

}
