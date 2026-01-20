package com.crm.Pom;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class Dashboard {

	    @FindBy(xpath = "//span[text()='Dashboard']")
	    private WebElement dashboardHeader;

	    @FindBy(xpath = "//span[text()='Admin']")
	    private WebElement adminMenu;

	    @FindBy(xpath = "//span[text()='PIM']")
	    private WebElement pimMenu;

	    public Dashboard(WebDriver driver) {
	        PageFactory.initElements(driver, this);
	    }

	    public WebElement dashboardHeader() {
	        return dashboardHeader;
	    }

	    public WebElement adminMenu() {
	        return adminMenu;
	    }

	    public WebElement pimMenu() {
	        return pimMenu;
	    }
	}

