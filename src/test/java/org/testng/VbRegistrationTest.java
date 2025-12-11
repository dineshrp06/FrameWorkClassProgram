package org.testng;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import framework.com.BaseClass;
import pom.com.Vtech;

public class VbRegistrationTest extends BaseClass {

	String excel = "C:\\Users\\Administrator\\OneDrive\\Desktop\\dinesh.xlsx";

	@BeforeTest
	public void setUp() {

		BrowserLaunch();
		maximzeWindow();
		launchUrl("https://vinothqaacademy.com/demo-site/");
	}

	@Test
	public void registerForm() throws EncryptedDocumentException, IOException {

		String fname = readExcel(excel, "VbLogin", 0, 0);

		String lname = readExcel(excel, "VbLogin", 0, 1);

		String address = readExcel(excel, "VbLogin", 0, 2);

		String mail = readExcel(excel, "VbLogin", 0, 3);

		String date = readExcel(excel, "VbLogin", 0, 4);

		String phoneNo = readExcel(excel, "VbLogin", 0, 5);

		String query = readExcel(excel, "VbLogin", 0, 6);

		Vtech v = new Vtech();

		v.Vtechlogin(fname, lname, address, mail, date, phoneNo, query);

		
		  Assert.assertEquals(v.getFirstName().getAttribute("value"),fname);
		  
		  Assert.assertEquals(v.getLastName().getAttribute("value"),lname);
		  
		  Assert.assertEquals(v.getAddress().getAttribute("value"),address);
		  
		 
	}

}
