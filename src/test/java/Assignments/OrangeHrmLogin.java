package Assignments;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.BaseClass.OrangeHrmBase;

public class OrangeHrmLogin extends OrangeHrmBase
{

	@Test
	public void VerifyOrangeHrmLogin()
	{
		String expected_url= "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		
		assertEquals(driver.getCurrentUrl(), expected_url,"login is failed");
		System.out.println("login is successfull");
		
		
	}
	

	@Test
	public void verifyAdminModule()
	{
		 WebElement adminModule = driver.findElement(By.xpath("//span[text()='Admin']"));
		 assertTrue(adminModule.isDisplayed(),"admin module is not displayed on home page");
		 System.out.println("Admin module is displayed on home page");
		 
	}

}
