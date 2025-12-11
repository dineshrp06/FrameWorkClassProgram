package junit;

import org.junit.Test;

import framework.com.BaseClass;
import pom.com.BookingHotelPage;
import pom.com.SearchHotelpage;
import pom.com.SelectHotelPage;
import pom.com.login;

public class AdactinBookingTest extends BaseClass {

	@Test
	public void bookRoom() {

		BrowserLaunch();
		maximzeWindow();
		launchUrl("https://adactinhotelapp.com/index.php");

		// login page
		login l = new login();

		l.logindo("dinesh0607", "Dineshrp06@gmail");

		// Search Hotel Page
		SearchHotelpage shp = new SearchHotelpage();

		shp.searchHotel("Sydney", "HotelCreek", "Standard", "1-one", "10/12/2025", "11/12/2025", "1-One", "0-None");

		// Select Hotel Page
		SelectHotelPage sh = new SelectHotelPage();
		sh.selectHotel();
		
		//Booking hotel Page
		
		BookingHotelPage bhp = new BookingHotelPage();
		
		bhp.book("Dinesh", "kumar", "Beach Road cuddalore", "9003697316123456", "MASTER", "December", "2026", "563");

	}

}
