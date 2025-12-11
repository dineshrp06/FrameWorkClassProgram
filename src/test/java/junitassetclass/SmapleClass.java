package junitassetclass;

import org.junit.Assert;
import org.junit.Test;

public class SmapleClass {
	
	@Test
	public void login() {
		
		System.out.println("===========start==========");
		Assert.assertTrue("verfity the UserName", true);
		Assert.assertTrue("verfity the pasword", false);
		Assert.assertTrue("verfity the login", true);
		System.out.println("=========End=============");
	}
	
	@Test
	public void login2() {
		
		System.out.println("Sucessfully login");
	}
	
	
	
}
