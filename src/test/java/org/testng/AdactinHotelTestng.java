package org.testng;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import framework.com.BaseClass;
import pom.com.BookingHotelPage;
import pom.com.SearchHotelpage;
import pom.com.SelectHotelPage;
import pom.com.login;

public class AdactinHotelTestng extends BaseClass {

	@BeforeTest
	public void launchBrowser() {

		BrowserLaunch();
		maximzeWindow();
		launchUrl("https://adactinhotelapp.com/index.php");

	}
    
	@Test
	public void bookingTest() {
		// login
		login lg = new login();
		lg.logindo("dinesh0607", "Dineshrp06@gmail");

		// search hotel
		SearchHotelpage sh = new SearchHotelpage();
		sh.searchHotel("Sydney", "HotelCreek", "Standard", "1-one", "10/12/2025", "11/12/2025", "1-One", "0-None");

		// select hotel
		SelectHotelPage sp = new SelectHotelPage();
		sp.selectHotel();

		// booking

		BookingHotelPage bhp = new BookingHotelPage();

		bhp.book("Dinesh", "kumar", "Beach Road cuddalore", "9003697316123456", "MASTER", "December", "2026", "563");

	}
    @AfterTest
	public void close() {

		quitBrowser();
	}

}
