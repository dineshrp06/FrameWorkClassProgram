package org.denmoqaProject;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import framework.com.BaseClass;

public class RegisterPagePOM extends BaseClass {
	
	public RegisterPagePOM() {
		
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id = "firstname")
	private WebElement firstName;
	
	@FindBy(id = "lastname")
	private WebElement lastName;
	
	@FindBy(id = "userName")
	private WebElement username;
	
	@FindBy(id = "password")
	private WebElement pasword;
	
	@FindBy(id = "register")
	private WebElement submit;

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPasword() {
		return pasword;
	}
	
	public WebElement getSubmit() {
		return submit;
	}

	public void register(String f, String l,String u,String p) {
		
		firstName.sendKeys(f);
		lastName.sendKeys(l);
		username.sendKeys(u);
		pasword.sendKeys(p);
		//submit.click();
	}
	

}
