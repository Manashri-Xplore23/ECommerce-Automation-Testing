package com_ShoppersStack;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ShopCart {
	WebDriver driver;
	public ShopCart(WebDriver driver){
		PageFactory.initElements(driver,this);
		this.driver=driver;
	}

	@FindBy(xpath="//a[@id='cart' and @name='cart']") 
	private WebElement cart;
	// @FindBy(xpath="//span[text()='Continue Shopping']/parent::button") WebElement home;
	
	public void cart() {
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    wait.until(ExpectedConditions.elementToBeClickable(cart)).click();
	        cart.click();
	 //  wait.until(ExpectedConditions.elementToBeClickable(home)).click();
	 //      home.click();
	        
	        
	        
	}
	
	
	
}
