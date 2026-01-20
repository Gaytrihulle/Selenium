package Execution1;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Login {

	@Test(groups = "integration")
	public  void rcb() 
	{
		WebDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    	driver.get("https://www.royalchallengers.com/");
    	driver.quit();

	}

	@Test(groups = "integration")
	public  void mi() 
	{
		WebDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    	driver.get("https://www.mumbaiindians.com/");
    	driver.quit();
    	fail("Because of umpire");

	}
	
	@Test(groups = "integration")
	public  void csk() 
	{
		WebDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    	driver.get("https://www.chennaisuperkings.com/");
    	driver.quit();
     }
}

