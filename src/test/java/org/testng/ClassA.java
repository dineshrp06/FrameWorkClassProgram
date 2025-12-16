package org.testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ClassA {
	/*
	 * @Test(dataProvider = "sampleData") public void sample(String x,String y) {
	 * 
	 * System.out.println(x); System.out.println(y); }
	 */
	
	@DataProvider(name="sampleData")
	public Object[][] login() {
		
		Object[][] objects = new Object[][] {{"dinesh0607","Dineshrp06@gmail"}};
		
		
		/*
		 * objects[0][0]="dinesh0607"; objects[0][1]="Dineshrp06@gmail"; //
		 * objects[1][0]="abi@gmail.com"; //objects[1][1]="abi@123";
		 */		
		return objects;
		
	}
	@DataProvider(name="seachPage")
	public Object[][] serachData(){
		
		Object[][] objects = new Object[][] {{"Sydney", "HotelCreek", "Standard", "1-one", "10/12/2025", "11/12/2025", "1-One", "0-None"}};
		
		return objects;
		
	}
	
	
	
	


}
