package org.testng;

import org.testng.annotations.Test;

public class sampleB {
	
	@Test
	public void empName() {
		
		System.out.println("Dinesh");
	}
	@Test(groups = "smoke")
	public void empId() {
		
		System.out.println("12345");
	}

}
