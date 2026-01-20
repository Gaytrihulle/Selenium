package Execution1;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Books {


	@Test(groups = "smoke")
	public void facebook()
	{
		WebDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    	driver.get("https://www.facebook.com/");
    	driver.quit();

	}
	
	@Test(groups = "smoke")
	public void Amazon() 
	{
		WebDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    	driver.get("https://www.amazon.in/");
    	driver.quit();
    	fail("Amazon");
	}
	
	@Test(groups = "smoke")
	public void Spotify()
	{
		WebDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    	driver.get("https://www.spotify.com/");
    	driver.quit();
	}
}
