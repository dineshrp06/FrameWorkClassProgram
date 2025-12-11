package pom.com;



import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import framework.com.BaseClass;

public class BookingHotelPage  extends BaseClass{
	
	public BookingHotelPage() {
		
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id = "first_name")
	private WebElement firstName;
	
	@FindBy(id = "last_name")
	private WebElement lastName;
	
	@FindBy(id = "address")
	private WebElement billingAddress;
	
	@FindBy(id = "cc_num")
	private WebElement creditCardNo;
	
	@FindBy(id = "cc_type")
	private WebElement creditCardType;
	
	@FindBy(id = "cc_exp_month")
	private WebElement expirymonth;
	
	@FindBy(id = "cc_exp_year")
	private WebElement expirtYear;
	
	@FindBy(id = "cc_cvv")
	private WebElement cvvNo;
	
	@FindBy(id = "book_now")
	private WebElement bookNow;

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getBillingAddress() {
		return billingAddress;
	}

	public WebElement getCreditCardNo() {
		return creditCardNo;
	}

	public WebElement getCreditCardType() {
		return creditCardType;
	}

	public WebElement getExpirymonth() {
		return expirymonth;
	}

	public WebElement getExpirtYear() {
		return expirtYear;
	}

	public WebElement getCvvNo() {
		return cvvNo;
	}

	public WebElement getBookNow() {
		return bookNow;
	}
	
	public void book(String fn,String ln,String address,String cardNo,String cardType,String month,String year,String cvv) {
		sendKeys(firstName, fn);
		sendKeys(lastName, ln);
		sendKeys(billingAddress, address);
		sendKeys(creditCardNo, cardNo);
		sendKeys(creditCardType, cardType);
		sendKeys(expirymonth, month);
		sendKeys(expirtYear, year);
		sendKeys(cvvNo, cvv);
		click(bookNow);
	}
	

}
