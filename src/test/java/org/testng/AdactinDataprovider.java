package org.testng;

import org.testng.annotations.Test;

import framework.com.BaseClass;

import pom.com.SearchHotelpage;
import pom.com.SelectHotelPage;
import pom.com.login;

public class AdactinDataprovider extends BaseClass{
	
	@Test(dataProvider = "sampleData",dataProviderClass = ClassA.class)
	public void homePage(String userName,String password) {
		
		BrowserLaunch();
		maximzeWindow();
		launchUrl("https://adactinhotelapp.com/index.php");
		
		login lg = new 	login();
		lg.logindo(userName,password);
		
	}
	@Test(dataProvider = "seachPage",dataProviderClass = ClassA.class)
	public void searchhotel(String loc,String hot,String roomty,String noRooms,String checkin,String checkout,String adu,String child) {
		
		SearchHotelpage s = new SearchHotelpage();
		s.searchHotel(loc, hot, roomty, noRooms, checkin, checkout, adu, child);
	}
	
	@Test
	public void selectHotel() {
		
		SelectHotelPage sp = new SelectHotelPage();
		sp.selectHotel();
		quitBrowser();
		
	}
	
	
}
