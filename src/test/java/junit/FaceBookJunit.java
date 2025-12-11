package junit;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import framework.com.BaseClass;

public class FaceBookJunit extends BaseClass {

	@BeforeClass
	public static void LoginPage() {
		
		BrowserLaunch();
		maximzeWindow();
		launchUrl("https://en-gb.facebook.com/");
		
	}
	
	@Test
	public void verifyInputFileds() {

		WebElement txtEmail = driver.findElement(By.id("email"));
		txtEmail.sendKeys("dineshrp06");

		String domProperty = txtEmail.getDomProperty("value");
		Assert.assertEquals("Verify the Username", "dineshrp06", domProperty);

		WebElement password = driver.findElement(By.id("pass"));
		password.sendKeys("dineshrp06@gmail");

		String domProperty2 = password.getDomProperty("value");
		Assert.assertEquals("Verify the password", "dineshrp06@gmail", domProperty2);
		
		WebElement button = driver.findElement(By.name("login"));
		button.click();
		
		getCurentUrl();
		 getTitle();

	}
	
	@AfterClass
	public static void tearDown() {
		driver.quit();
	}

}
