package AuditCompaninonTesting;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AuditCompanion {

	@Test
	public void test() {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://dev.auditcompanion.com.au/");
		driver.manage().window().maximize();
		System.out.println("Login Sucessfull");
		driver.quit();
			
	}

}
