package org.testng;

import org.testng.annotations.Test;

import framework.com.BaseClass;
import pom.com.FacebookLogin;

public class ClassB extends BaseClass{
	
	@Test(dataProvider = "sampleData",dataProviderClass = ClassA.class)
	public void fbLogin(String userName,String password ) {
		
		BrowserLaunch();
		maximzeWindow();
		launchUrl("https://www.facebook.com/");
		
		FacebookLogin fb = new FacebookLogin();
		//fb.facebooksingin(userName,password);
		
	}

}
