package org.testng;

import org.testng.annotations.Test;

public class sampleC {
	
	@Test
	public void laptopName() {
		System.out.println("HP");
	}
	@Test(groups = "smoke")
	public void laptopId() {
		
		System.out.println("i3");
	}

}
