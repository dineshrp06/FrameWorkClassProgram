package org.testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParallelBrowser {
	
	WebDriver driver;
	
	@Parameters("browser")
	@Test
	public void openBrowser(String browser) {
		if (browser.equalsIgnoreCase("chrome")) {
			driver= new ChromeDriver();
			
		}
		else if (browser.equalsIgnoreCase("ie")) {
			driver= new InternetExplorerDriver();
			
		}
		
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		System.out.println("title"+driver.getCurrentUrl());
		driver.quit();
	}

}
