package pom.com;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import framework.com.BaseClass;

public class naukriRegisterForm extends BaseClass{
	
	public naukriRegisterForm() {
		
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id = "name")
	private WebElement fullName;
	
	@FindBy(id = "email")
	private WebElement emailId;
	
	@FindBy(id = "password")
	private WebElement passWord;
	
	@FindBy(id = "mobile")
	private WebElement mobileNumber;
	
	@FindBy(xpath = "//p[text()='  I have work experience (excluding internships)']")
	private WebElement experience;
	
	@FindBy(xpath = "(//h2[@class=\"main-3\"])[2]")
	private WebElement fresher;
	
	@FindBy(id = "resumeUpload")
	private WebElement resume;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement registerNow;

	public WebElement getFullName() {
		return fullName;
	}

	public WebElement getEmailId() {
		return emailId;
	}

	public WebElement getPassWord() {
		return passWord;
	}

	public WebElement getMobileNumber() {
		return mobileNumber;
	}

	public WebElement getExperience() {
		return experience;
	}

	public WebElement getFresher() {
		return fresher;
	}

	public WebElement getResume() {
		return resume;
	}

	public WebElement getRegisterNow() {
		return registerNow;
	}
	
	public void regisertUser(String name,String email,String pass,String mobileNo) {
		
		sendKeys(fullName, name);
		sendKeys(emailId, email);
		sendKeys(passWord, pass);
		sendKeys(mobileNumber, mobileNo);
	}
}
