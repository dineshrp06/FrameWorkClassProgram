package framework.com;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import net.bytebuddy.asm.Advice.Argument;

public class BaseClass {

	public static WebDriver driver;
	static Actions actions;

	// Browser Launch
	public static void BrowserLaunch() {

		driver = new ChromeDriver();
		actions = new Actions(driver);

	}

	// Maximize Window
	public static void maximzeWindow() {
		driver.manage().window().maximize();
	}

	// Get the URl Method
	public static void launchUrl(String Url) {
		driver.get(Url);
	}

	// Get The Title Method
	public static String getTitle() {

		String title = driver.getTitle();
		return title;

	}

	// Get The Current URL Method
	public static String getCurentUrl() {

		String currentUrl = driver.getCurrentUrl();
		return currentUrl;
	}

	// Close Method
	public static void closebrowser() {
		
		driver.close();
	}
	
	//quit
	public static void quitBrowser() {
		driver.quit();
	}

	// SendKeys Method
	public static void sendKeys(WebElement element, String value) {

		element.sendKeys(value);

	}

	// Locator ID Method
	public static WebElement locatorId(String id) {

		WebElement element = driver.findElement(By.id(id));

		return element;

	}

	// LocatorName Method
	public static WebElement locatorName(String name) {

		WebElement element = driver.findElement(By.name(name));
		return element;

	}

	// Click Method
	public static void click(WebElement element) {

		element.click();

	}

	// DoubleClick Method
	public static void doubleclick(WebElement element) {

		actions.doubleClick(element).perform();

	}

	// Right Click Method
	public static void rightclick(WebElement element) {

		actions.contextClick(element).perform();
	}

	// Alter Methods This Simple Alert

	public static void simpleAlert() {

		driver.switchTo().alert().accept();
	}

	// Confirm Alter Method
	public static void confirmAlter() {

		driver.switchTo().alert().dismiss();
	}

	// Prompt Alter Method
	public static void promptAlter(String value) {
		Alert alert = driver.switchTo().alert();
		alert.sendKeys(value);
		alert.accept();
	}

	// windows handling
	public static void switchToNewtab() {

		String parentwindow = driver.getWindowHandle();
		System.out.println(parentwindow);
		Set<String> allwindow = driver.getWindowHandles();
		System.out.println(allwindow);
		for (String s : allwindow) {
			if (!parentwindow.equals(allwindow)) {
				driver.switchTo().window(s);
			}
		}
		driver.switchTo().window(parentwindow);
		System.out.println("succesfully");
	}
	
	//Scroll Down The Page
	public static void scrollIntoView(Object element) {
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		js.executeScript("arguments[0].scrollIntoView(false);",element);
		
		
	}
	
	//frames methods
	
	public static void switchToFrameByIndex(int index) {
		
		driver.switchTo().frame(index);
	}
	
	public static void switchToFrameById(String id) {
		
		driver.switchTo().frame(id);
	}
	
	public static void switchToByElement(WebElement element) {
		
		driver.switchTo().frame(element);
	}
	
	public static void switchToParentFrame() {
		
		driver.switchTo().parentFrame();
	}
	
	public static void switchToMainpage() {
		
		driver.switchTo().defaultContent();
	}
	
	//Drop Down methods
	//select by visible text
	public static void selectText(WebElement element,String text) {
		
		Select s = new Select(element);
		s.selectByVisibleText(text);
		
		
	}
	
	public static void waitFor(int sec) throws InterruptedException {
		
		Thread.sleep(sec*1000);
	}
	
	//Check Box
	public static void selectCheckBox(WebElement element) {
		
		if(element.isSelected());
		
	}
	
	//Excel read inside
	
	public static String readExcel(String filePath,String sheetName,int row ,int col) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis = new FileInputStream("C:\\Users\\Administrator\\OneDrive\\Desktop\\dinesh.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet = wb.getSheet("VbLogin");
		Row r = sheet.getRow(row);
		Cell c = r.getCell(col);
		return c.toString();
		
	}
	

	
}
