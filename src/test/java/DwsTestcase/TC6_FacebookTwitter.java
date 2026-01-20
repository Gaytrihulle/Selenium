package DwsTestcase;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import Base.BaseClass;

public class TC6_FacebookTwitter extends BaseClass{

	@Test
	public void FacebookTwitterAccount() throws InterruptedException
	{
		//Verify the page by using url 
				String expectedUrl = "https://demowebshop.tricentis.com/";
				String actualUrl = driver.getCurrentUrl();

				if (actualUrl.equals(expectedUrl)) 
				{
				    System.out.println("Page verified successfully");
				} 
				else 
				{
				    System.out.println("Page verification failed");
				}
				
				login();
				
				 String dwsHandle = driver.getWindowHandle();
			       // System.out.println(dwsHandle);
			        Actions act = new Actions(driver);
			        act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
			        Thread.sleep(1000);

			       
			        List<WebElement> products = driver.findElements(By.xpath("//div[@class='column follow-us']//a"));
			        for (WebElement web : products) 
				    {
					    act.keyDown(Keys.CONTROL).click(web).perform();
					    Thread.sleep(1000);
					    
				   }
				    Thread.sleep(1000);
				    
				 // Get all window handles
				    Set<String> allHandles = driver.getWindowHandles();

				    for (String handle : allHandles) {

				        if (!handle.equals(dwsHandle)) {

				            driver.switchTo().window(handle);
				            String currentUrl = driver.getCurrentUrl();
				            System.out.println("Child URL : " + currentUrl);

				            // FACEBOOK – Create New Account
				            if (currentUrl.contains("facebook")) 
				            {
				                try 
				                {
				                    driver.findElement(By.xpath("//a[text()='Create new account')]")).click();
				                    System.out.println("Facebook Create Account clicked");
				                } 
				                catch (Exception e) 
				                {
				                    System.out.println("Facebook Create Account button not found");
				                }
				            }

				            // TWITTER – Create Account
				            if (currentUrl.contains("twitter")) 
				            {
				                try 
				                {
				                    driver.findElement(By.xpath("//span[text()='Create account']")).click();
				                    System.out.println("Twitter Create Account clicked");
				                } 
				                catch (Exception e) 
				                {
				                    System.out.println("Twitter Create Account button not found");
				                }
				            }

				            // Close ONLY child window
				            driver.close();
				        }
				    }

				    // Switch back to DWS parent window
				    driver.switchTo().window(dwsHandle);

				  logout();
	}
}
