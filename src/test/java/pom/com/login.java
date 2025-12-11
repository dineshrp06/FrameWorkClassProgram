package pom.com;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import framework.com.BaseClass;

public class login extends BaseClass{
	
	public login() {
		
		PageFactory.initElements(driver, this);
	}
		
	@FindBy(id="username")
	private WebElement UserName;
    
    @FindBy(id="password")
    private WebElement Password;
    
    @FindBy(id="login")
    private WebElement Button;

	public WebElement getUserName() {
		return UserName;
	}

	public WebElement getPassword() {
		return Password;
	}

	public WebElement getButton() {
		return Button;
	}
    
    public void logindo(String username,String password) {
    	
    	sendKeys(UserName,username);
    	sendKeys(Password,password);
    	click(Button);
    }
    
    //get current URL
    public static String getCurentUrl() {

		String currentUrl = driver.getCurrentUrl();
		return currentUrl;
		
	}
    
}



