package DwsTestcase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import Base.BaseClass;

public class TC1_AddGiftCard extends BaseClass {

	@Test
	public void addGiftCard() throws InterruptedException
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
		
		//Scroll down  and Click 25$ gift cart 
		Actions act = new Actions(driver);
		WebElement giftCard = driver.findElement(By.linkText("$25 Virtual Gift Card"));
		act.scrollToElement(giftCard).perform();
		giftCard.click();
		Thread.sleep(3000);
		
		//Fill all the gift cart details  
		driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Rahi");
		Thread.sleep(3000);
		
		driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("rahi@gmail.com");
		Thread.sleep(3000);
		
		driver.findElement(By.id("giftcard_2_Message")).sendKeys("Happy Shopping");
		Thread.sleep(3000);
		
		// Change the quantity to 2 
		WebElement qty = driver.findElement(By.id("addtocart_2_EnteredQuantity"));
		qty.clear();
		qty.sendKeys("2");
		Thread.sleep(3000);
		
		// Click add to cart
		driver.findElement(By.id("add-to-cart-button-2")).click();
		Thread.sleep(3000);
		
		//Verify the 25$ gift cart  which is added successfully in shopping cart  . 
		driver.findElement(By.linkText("shopping cart")).click();
		Thread.sleep(3000);
		
		WebElement product = driver.findElement(By.xpath("//a[text()='$25 Virtual Gift Card']"));
		
		if (product.isDisplayed()) 
		{
			System.out.println("Product successfully added to shopping cart");
		} 
		else 
		{
             System.out.println("Product NOT added to shopping cart");
		}
		
		
		logout();
		
	}
	
	
}
