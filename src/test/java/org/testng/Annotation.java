package org.testng;

import org.testng.annotations.Test;

public class Annotation {
	
    @Test(priority = -10)
	public void month01() {
		
		System.out.println("January");

	}
    @Test(priority = -5)
	public void month02() {
		
		System.out.println("February");	

	}
    @Test
	public void month03() {
		
		System.out.println("March");

	}
    @Test(priority = 4)
	public void month04() {
		
		System.out.println("April");

	}
 
}
