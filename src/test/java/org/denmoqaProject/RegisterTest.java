package org.denmoqaProject;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.junit.Test;

import framework.com.BaseClass;

public class RegisterTest extends BaseClass{
	
	@Test
	public void formRegistration() throws EncryptedDocumentException, IOException {
		
		BrowserLaunch();
		maximzeWindow();
		launchUrl("https://demoqa.com/register");
		
		/*
		 * String f = readExcel(1,0); String l = readExcel(1,1); String u =
		 * readExcel(1,2); String p = readExcel(1,3);
		 * 
		 * RegisterPagePOM rp = new RegisterPagePOM(); rp.register(f, l, u, p);
		 */
		
	}

}
