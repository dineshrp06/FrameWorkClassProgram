package junit;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.junit.Test;

import framework.com.BaseClass;

public class NaukriRegisterTest extends BaseClass{
	
	@Test
	public void registerForm() throws EncryptedDocumentException, IOException {
		
		BrowserLaunch();
		maximzeWindow();
		launchUrl("https://www.naukri.com/registration/createAccount");
		
		// String name = readExcel(1,1);
		// String email = readExcel(1, 1);
	}

}
