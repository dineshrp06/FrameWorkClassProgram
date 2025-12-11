package pom.com;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import framework.com.BaseClass;

public class SelectHotelPage extends BaseClass{
	
	public SelectHotelPage() {
		
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id = "radiobutton_0")
	private WebElement radioButton;
	
	@FindBy(id = "continue")
	private WebElement btuContinue;

	public WebElement getRadioButton() {
		return radioButton;
	}

	public WebElement getBtuContinue() {
		return btuContinue;
	}
	
	public void selectHotel() {
		
		click(radioButton);
		click(btuContinue);
	}

}
