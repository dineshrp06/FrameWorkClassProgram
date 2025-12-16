package pom.com;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import framework.com.BaseClass;

public class PracticeLogin extends BaseClass{
	
	public PracticeLogin() {
		
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id = "username")
	private WebElement userName;
	
	@FindBy(id = "password")
	private WebElement password;
	
	@FindBy(id = "submit")
	private WebElement submit;

	public WebElement getUserName() {
		return userName;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getSubmit() {
		return submit;
	}
	
	
	public void PracticeLoginpage(String uNmae,String Pass) {
		
		sendKeys(userName, uNmae);
		sendKeys(password, Pass);
		click(submit);
	}
	
	
	

}
