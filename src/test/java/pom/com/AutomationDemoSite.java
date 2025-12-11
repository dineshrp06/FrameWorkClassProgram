package pom.com;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import framework.com.BaseClass;

public class AutomationDemoSite extends BaseClass {

	public AutomationDemoSite() {

		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//input[@placeholder='First Name']")
	private WebElement FirstName;

	@FindBy(xpath = "//input[@placeholder='Last Name']")
	private WebElement LastName;

	@FindBy(xpath = "//textarea[@ng-model='Adress']")
	private WebElement Adress;

	@FindBy(xpath = "//input[@type='email']")
	private WebElement Email;

	@FindBy(xpath = "//input[@ng-model='Phone']")
	private WebElement Phone;

	@FindBy(id = "msdd")
	private WebElement Languages;

	@FindBy(id = "Skills")
	private WebElement Skills;

	@FindBy(id = "countries")
	private WebElement Country;

	@FindBy(xpath = "//span[@role='combobox']")
	private WebElement SelectCountryDrop;

	@FindBy(xpath = "//li[contains(text(),'India')]")
	private WebElement SelectCountryIndia;

	@FindBy(xpath = "//input[@value='Male']")
	private WebElement genderMale;

	@FindBy(xpath = "//input[@value='FeMale']")
	private WebElement genderFemale;

	@FindBy(xpath = "//input[@value='Cricket']")
	private WebElement chkCricket;

	@FindBy(xpath = "//input[@value='Movies']")
	private WebElement chkMovies;

	@FindBy(id = "checkbox3")
	private WebElement chkHockey;

	@FindBy(id = "yearbox")
	private WebElement year;

	@FindBy(xpath = "//select[@placeholder='Month']")
	private WebElement month;

	@FindBy(id = "daybox")
	private WebElement day;

	@FindBy(id = "firstpassword")
	private WebElement pasword;

	@FindBy(id = "secondpassword")
	private WebElement confirmpasword;
	
	@FindBy(id = "submitbtn")
	private WebElement submit;

	public WebElement getSubmit() {
		return submit;
	}

	public WebElement getLanguages() {
		return Languages;
	}

	public WebElement getSkills() {
		return Skills;
	}

	public WebElement getCountry() {
		return Country;
	}

	public WebElement getSelectCountryDrop() {
		return SelectCountryDrop;
	}

	public WebElement getSelectCountryIndia() {
		return SelectCountryIndia;
	}

	public WebElement getPhone() {
		return Phone;
	}

	public WebElement getFirstName() {
		return FirstName;
	}

	public WebElement getLastName() {
		return LastName;
	}

	public WebElement getAdress() {
		return Adress;
	}

	public WebElement getEmail() {
		return Email;
	}

	public WebElement getGenderMale() {
		return genderMale;
	}

	public WebElement getGenderFemale() {
		return genderFemale;
	}

	public WebElement getChkCricket() {
		return chkCricket;
	}

	public WebElement getChkMovies() {
		return chkMovies;
	}

	public WebElement getChkHockey() {
		return chkHockey;
	}

	public WebElement getYear() {
		return year;
	}

	public WebElement getMonth() {
		return month;
	}

	public WebElement getDay() {
		return day;
	}

	public WebElement getPasword() {
		return pasword;
	}

	public WebElement getConfirmpasword() {
		return confirmpasword;
	}

	public void AutomationDemoSiteSingUp(String FName, String LName, String adress, String email, String phone,
			String Fpasword, String Cpasword) throws InterruptedException {

		sendKeys(FirstName, FName);
		sendKeys(LastName, LName);
		sendKeys(Adress, adress);
		sendKeys(Email, email);
		sendKeys(Phone, phone);
		sendKeys(pasword, Fpasword);
		sendKeys(confirmpasword, Cpasword);
		

	}

}
