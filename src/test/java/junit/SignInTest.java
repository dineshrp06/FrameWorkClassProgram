package junit;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import framework.com.BaseClass;

public class SignInTest extends BaseClass {

	@BeforeClass
	public static void start() {

		BrowserLaunch();
		maximzeWindow();
		launchUrl("https://demo.automationtesting.in/SignIn.html");

	}

	@Test
	public void verifyinputData() {

		WebElement email = driver.findElement(By.xpath("//input[@placeholder='E mail']"));
		email.sendKeys("Dinesh");

		String domProperty = email.getDomProperty("value");
		Assert.assertEquals("Verfity  the email", "Dinesh", domProperty);

	}

	@AfterClass
	public static void quit() {

		driver.quit();
	}

}
