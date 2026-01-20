package testCase;

import static org.testng.Assert.fail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.BaseClass.DwsBase;

public class WithBaseClass extends DwsBase {

	@Test
	public void tc_001() throws InterruptedException
	{
	  String test_data = "jewelry";
     WebElement searchfield = driver.findElement(By.id("small-searchterms"));
     searchfield.sendKeys(test_data);
     
     if(test_data.equals(searchfield.getAttribute("value")))
     {
    	 System.out.println("data is successfully passed");
     }
     
     else
     {
    	// postCondition();     we can call this but in console get it failures
    	 fail("data is not present and defect is found");
     }
   }
}

