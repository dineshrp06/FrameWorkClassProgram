package pom.com;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import framework.com.BaseClass;

public class Vtech extends BaseClass{
	
	public Vtech() {
		
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id = "vfb-5")
	private WebElement firstName;
	
	@FindBy(id = "vfb-7")
	private WebElement lastName;
	
	@FindBy(xpath = "//input[@type='radio']")
	private WebElement gender;
	
	@FindBy(xpath = "//input[@type='checkbox']")
	private WebElement courseIntrested;
	
	@FindBy(id = "vfb-13-address")
	private WebElement address;
	
	@FindBy(id = "vfb-14")
	private WebElement email;
	
	@FindBy(id = "vfb-18")
	private WebElement demoDate;
	
	@FindBy(id = "vfb-19")
	private WebElement mobileNo;
	
	@FindBy(id = "vfb-23")
	private WebElement enterQuery;

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getGender() {
		return gender;
	}

	public WebElement getCourseIntrested() {
		return courseIntrested;
	}

	public WebElement getAddress() {
		return address;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getDemoDate() {
		return demoDate;
	}

	public WebElement getMobileNo() {
		return mobileNo;
	}

	public WebElement getEnterQuery() {
		return enterQuery;
	}
	
	
	  public void Vtechlogin(String fName,String lName,String Add,String
	  Email,String Date,String phoneNo,String query) {
	  
	  sendKeys(firstName, fName); 
	  sendKeys(lastName, lName); 
	  click(gender);
	  //click(courseIntrested); 
	  sendKeys(address, Add); 
	  sendKeys(email, Email);
	  sendKeys(demoDate, Date); 
	  sendKeys(mobileNo, phoneNo); 
	  sendKeys(enterQuery,query);
	  
	  }
	 

}
