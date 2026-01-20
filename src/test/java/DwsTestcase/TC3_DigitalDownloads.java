package DwsTestcase;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Base.BaseClass;

public class TC3_DigitalDownloads extends BaseClass{

	@Test
	public void DigitalDownloads() throws InterruptedException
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
		
		// open digital download in different window   
		String parent = driver.getWindowHandle();
		driver.findElement(By.linkText("Digital downloads")).click();
		Thread.sleep(2000);
		
		Set<String> windows = driver.getWindowHandles();
		for (String str : windows)
		{
			 driver.switchTo().window(str);
			if (driver.getTitle().contains("Digital downloads")) 
			{
		        break;
		    }
		}
		
		// Add all the product by using findElements 
		List<WebElement> addToCart = driver.findElements(By.xpath("//input[@value='Add to cart']"));
		Thread.sleep(2000);
		
		for (WebElement btn : addToCart) 
		{
			btn.click();
		}
		
		//click on shopping cart
		driver.findElement(By.linkText("shopping cart")).click();
		Thread.sleep(2000);
		
		 //  find highest price product
        List<WebElement> allPrices = driver.findElements(By.xpath("//span[@class='product-unit-price']"));
        Thread.sleep(2000);

        double highestPrice = 0.0;
        int highestIndex = 0;

        for (int i = 0; i < allPrices.size(); i++)
        {  
            String priceText = allPrices.get(i).getText();

            double price = Double.parseDouble(priceText);

            if (price > highestPrice) 
            {
                highestPrice = price;
                highestIndex = i;
            }
        }
        
        
	     // Remove the product which is having highest price 
	        driver.findElement(By.xpath("(//input[@name='removefromcart'])[" + (highestIndex + 1) + "]")).click();
	        Thread.sleep(2000);

	        // update shopping cart
	        driver.findElement(By.xpath("//input[@value='Update shopping cart']")).click();
	        Thread.sleep(2000);

	        //Verify whether that product is successfully removed  
	        int afterCount = driver.findElements(
	                By.xpath("//span[@class='product-unit-price']")).size();

	        if (afterCount < allPrices.size()) {
	            System.out.println("Product removed successfully");
	        } else {
	            System.out.println("Product removal failed");
	        }

	        logout();
	        
	}
	
}
