package AssertionMethods;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class MyntraHardSoftAssert {

	@Test(enabled=false)
	public void hardAssert() throws InterruptedException
	{
		
		String expected_url ="https://www.myntra.com/";
		//String expected_url ="https://www.myntra.com";         // execution is fail ...

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.myntra.com/");
		
		assertEquals(driver.getCurrentUrl(), expected_url,"iam not in targeted page");
		System.out.println("iam in my targeted page");
		
		Actions act = new Actions(driver);                          
		WebElement men = driver.findElement(By.xpath("//a[@data-group='men']"));
		act.moveToElement(men).perform();     // command to this line then also excution is fail...because jackets is not visible 
		
		Thread.sleep(2000);
		
		WebElement jackets = driver.findElement(By.xpath("//a[text()='Jackets' and @data-reactid='41']"));
		assertTrue(jackets.isDisplayed(),"jackets is not visible");
		System.out.println("Jackets is visible");
		
		
	}
	// access the non static method we create object 
	@Test
	public void softAssert() throws InterruptedException
	{
		String expected_url ="https://www.myntra.com/";
		//String expected_url ="https://www.myntra.com";         // if defect in the url/wrong url then also execution is pass ...

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.myntra.com/");
		
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(driver.getCurrentUrl(), expected_url,"iam not in targeted page");
		System.out.println("iam in my targeted page");
		
		Actions act = new Actions(driver);                          
		WebElement men = driver.findElement(By.xpath("//a[@data-group='men']"));
		act.moveToElement(men).perform();     // command to this line then also excution is fail...because jackets is not visible 
		
		Thread.sleep(2000);
		
		WebElement jackets = driver.findElement(By.xpath("//a[text()='Jackets' and @data-reactid='41']"));
		assertTrue(jackets.isDisplayed(),"jackets is not visible");
		System.out.println("Jackets is visible");
		
		driver.close();
		soft.assertAll();
	}
}
