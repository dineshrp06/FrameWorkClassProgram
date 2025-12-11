package pom.com;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import framework.com.BaseClass;

public class SearchHotelpage extends BaseClass {
	
	public SearchHotelpage() {
		
		PageFactory.initElements(driver, this);
			
	}
	
	@FindBy(id = "location")
	private WebElement location;
	
	@FindBy(id = "hotels")
	private WebElement hotels;
	
	@FindBy(id = "room_type")
	private WebElement roomType;
	
	@FindBy(id = "room_nos")
	private WebElement roomNos;
	
	@FindBy(id = "datepick_in")
	private WebElement checkIn;
	
	@FindBy(id = "datepick_out")
	private WebElement checkOut;
	
	@FindBy(id = "adult_room")
	private WebElement adults;
	
	@FindBy(id = "child_room")
	private WebElement childer;
	
	@FindBy(id = "Submit")
	private WebElement search;

	public WebElement getLocation() {
		return location;
	}

	public WebElement getHotels() {
		return hotels;
	}

	public WebElement getRoomType() {
		return roomType;
	}

	public WebElement getRoomNos() {
		return roomNos;
	}

	public WebElement getCheckIn() {
		return checkIn;
	}

	public WebElement getCheckOut() {
		return checkOut;
	}

	public WebElement getAdults() {
		return adults;
	}

	public WebElement getChilder() {
		return childer;
	}

	public WebElement getSearch() {
		return search;
	}
	
	public void  searchHotel(String loc,String hot,String roomty,String noRooms,String checkin,String checkout,String adu,String child) {
		
		sendKeys(location, loc);
		sendKeys(hotels, hot);
		sendKeys(roomType, roomty);
		sendKeys(roomNos, noRooms);
		sendKeys(checkIn, checkin);
		sendKeys(checkOut, checkout);
		sendKeys(adults, adu);
		sendKeys(childer, child);
		click(search);
		
	}
}
