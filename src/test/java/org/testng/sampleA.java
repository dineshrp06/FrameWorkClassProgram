package org.testng;

import org.testng.annotations.Test;

public class sampleA {
	
	@Test
	public void companyName() {
		
		System.out.println("TCS");
	}
	@Test(groups = "smoke")
	public void companyId() {
		
		System.out.println("TCS@123");
	}

}
