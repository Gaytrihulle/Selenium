package testCase;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.crm.BaseClass.OrangeHrmBase;

public class example extends OrangeHrmBase{

	@Test
	public void TC_01() 
	{
		driver.findElement(By.xpath("//span[text()='Admin']")).click();
	}
}
