package Execution2;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Electronics {


	@Test
	public  void jiomart() 
	{
		WebDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    	driver.get("https://www.jiomart.com/");
    	driver.quit();

	}

	@Test
	public  void bookMyShow() 
	{
		WebDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    	driver.get("https://in.bookmyshow.com/");
    	driver.quit();
    	fail("BookMyShow");

	}
	
	@Test
	public  void myntra() 
	{
		WebDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    	driver.get("https://www.myntra.com/");
    	driver.quit();
     }
}
