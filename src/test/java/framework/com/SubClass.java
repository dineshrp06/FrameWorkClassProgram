package framework.com;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SubClass extends BaseClass {

	private static WebElement element;

	public static void main(String[] args) throws InterruptedException {

		BrowserLaunch();
		maximzeWindow();

		
		/*
		 * //Adactin hotel page login
		 * 
		 * 
		 * launchUrl("https://adactinhotelapp.com/index.php"); WebElement userName
		 * =locatorId("username"); sendKeys(userName, "dinesh0607"); WebElement password
		 * = locatorId("password"); sendKeys(password, "Dineshrp06@gmail"); WebElement
		 * login = locatorId("login"); click(login);
		 * 
		 * 
		 * launchUrl("https://www.flipkart.com/"); System.out.println(getTitle());
		 * System.out.println(getCurentUrl()); WebElement search = locatorName("q");
		 * sendKeys(search, "iphone");
		 * 
		 * // Alter browser
		 * 
		 * launchUrl("https://www.omrbranch.com/softwaretestingtraininginchennaiomr");
		 * 
		 * WebElement currentBtn=
		 * driver.findElement(By.xpath("//button[text()='Click to see current date']"));
		 * click(currentBtn); simpleAlert();
		 * 
		 * WebElement futurebtn = driver.findElement(By.
		 * xpath("//button[text()='Double click to see future date']"));
		 * doubleclick(futurebtn); confirmAlter();
		 * 
		 * WebElement prompt = driver.findElement(By.
		 * xpath("//button[text()='Right click to enter past date']"));
		 * rightclick(prompt); promptAlter("22-11-2025"); Thread.sleep(2000);
		 * 
		 * // windows handling launchUrl("https://www.flipkart.com/"); WebElement
		 * search1 =locatorName("q"); sendKeys(search1, "samsung"); WebElement button =
		 * driver.findElement(By.xpath("//button[@type='submit']")); click(button);
		 * WebElement button1 = driver.findElement(By.xpath("//img[@loading='eager']"));
		 * click(button1); switchToNewtab();
		 */	 
		  //scroll method
			/*
			 * launchUrl("https://www.omrbranch.com/seleniumtraininginchennaiomr");
			 * WebElement scroll =
			 * driver.findElement(By.xpath("//button[text()='Click to see current date']"));
			 * scrollIntoView(scroll); Thread.sleep(2000);
			 */
		// Frame methods
		//Single iFrame
		/*
		 * launchUrl("https://demo.automationtesting.in/Frames.html");
		 * switchToFrameById("singleframe"); WebElement singleFrameText =
		 * driver.findElement(By.xpath("//input[@type='text']"));
		 * singleFrameText.sendKeys("Hello Single Frame"); switchToMainpage(); //Nested
		 * iframe WebElement iframe =
		 * driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']"));
		 * click(iframe);
		 * 
		 * WebElement nestedFrametext =
		 * driver.findElement(By.xpath("(//input[@type='text'])"));
		 * nestedFrametext.sendKeys("hello"); Thread.sleep(2000);
		 */
		
		//Drop Down Methods
		
		 launchUrl("https://demo.automationtesting.in/Register.html");
		 //skills
		 WebElement skills = driver.findElement(By.id("Skills"));
		 selectText(skills,"Java");
		 //Multi select language
		 WebElement language = driver.findElement(By.id("msdd"));
		click(language);
		WebElement english = driver.findElement(By.xpath("//a[text()='English']"));
		click(english);
		WebElement close = driver.findElement(By.xpath("//body"));
		click(close);
		//country 
		 driver.findElement(By.id("countries"));
		//selectText(country,"India");
		 WebElement box = driver.findElement(By.xpath("//span[@role='combobox']"));
		 click(box);
		WebElement type = driver.findElement(By.xpath("//input[@type='search']"));
		sendKeys(type,"india");
		WebElement Click = driver.findElement(By.xpath("//li[contains(text(),'India')]"));
		 click(Click);
		
		
		  // b.close();
		 
	}

}
