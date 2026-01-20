package Execution2;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Apparel {

	@Test
	public  void redBus() 
	{
		WebDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    	driver.get("https://www.redbus.in/");
    	driver.quit();

	}

	@Test
	public  void YouTube() 
	{
		WebDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    	driver.get("https://www.youtube.com/");
    	driver.quit();
    	fail("YouTube");

	}
	
	@Test
	public  void Nykaa() 
	{
		WebDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    	driver.get("https://www.nykaafashion.com/");
    	driver.quit();
     }
	
}
