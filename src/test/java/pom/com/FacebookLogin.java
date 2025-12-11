package pom.com;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import framework.com.BaseClass;

public class FacebookLogin extends BaseClass {
	
	
	public FacebookLogin() {
		
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(id="email")
	private WebElement UserName;
	
	@FindBy(id="pass")
	private WebElement PassWord;
	
	@FindBy(name="login")
	private WebElement LoginBtu;

	public WebElement getUserName() {
		return UserName;
	}

	public WebElement getPassWord() {
		return PassWord;
	}

	public WebElement getLoginBtu() {
		return LoginBtu;
	}

	public void facebooksingin(String email){
		
		sendKeys(UserName,email);
		
		 // sendKeys(PassWord, pass);			 
		
	}
	
	public void fb(String pass) {
		
		sendKeys(PassWord, pass);
		  click(LoginBtu);
	}
	
}
