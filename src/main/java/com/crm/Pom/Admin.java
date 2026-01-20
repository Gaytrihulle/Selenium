package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Admin {

	@FindBy(xpath = "//h5[text()='System Users']")
	public WebElement systemUsersHeader;
	
	@FindBy(xpath = "//label[text()='Username']/../following-sibling::div/input")
	public WebElement username;
	
	@FindBy(xpath = "//label[text()='User Role']/../following-sibling::div//div[contains(@class,'select-text')]")
	public WebElement userRole; 

	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
	public WebElement  employeeName;
	
    @FindBy(xpath = "//label[text()='Status']/../following-sibling::div//div[contains(@class,'select-text')]")
	public WebElement statusDropdown;
    
    @FindBy(xpath = "//button[@type='submit']")
    public WebElement searchButton;
    
    @FindBy(xpath = "//button[normalize-space()='Reset']")
    public WebElement resetButton;
    
    @FindBy(xpath = "//button[normalize-space()='Add']")
    private WebElement addButton;
    
 //  Constructor 
    public Admin(WebDriver driver) 
    {
        PageFactory.initElements(driver, this);
    }
    
 // ===== Getters =====
    public WebElement systemUsersHeader() {
        return systemUsersHeader;
    }

    public WebElement username() {
        return username;
    }

    public WebElement userRole() {
        return userRole;
    }

    public WebElement employeeName() {
        return employeeName;
    }

    public WebElement statusDropdown() {
        return statusDropdown;
    }

    public WebElement searchButton() {
        return searchButton;
    }

    public WebElement resetButton() {
        return resetButton;
    }

    public WebElement addButton() {
        return addButton;
    }

}
