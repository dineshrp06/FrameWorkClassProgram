package org.testng;

import org.testng.annotations.DataProvider;

public class DataProviderTest {
	
	@DataProvider(name="Authetication")
	public Object[][] credentials(){
		
		return new Object[][]{
		{"testuser1@gmail.com","pasword123"},
		{"testuser2@gmail.com","pasword456"},
		{"student","Password123"},
	};
		
	}

}
