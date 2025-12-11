package org.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameter {
	
	@Parameters({"UserName","Password"})
	@Test
	
	public void login(String userName,String password) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys(userName);
		
		WebElement txtPasword = driver.findElement(By.id("pass"));
		txtPasword.sendKeys(password);
		
		WebElement button = driver.findElement(By.name("login"));
		button.click();
		
	}

}
