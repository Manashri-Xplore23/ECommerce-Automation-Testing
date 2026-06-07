package build_001;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com_ShoppersStack.Signup;


public class Signup_Test {
	WebDriver driver;
	Signup signup;
	
	@BeforeMethod
	public void login_test() throws InterruptedException, IOException {
		 WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://shoppersstack.com/");
		Thread.sleep(200);
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	        wait.until(ExpectedConditions.elementToBeClickable(By.id("loginBtn"))).click();
	        wait.until(ExpectedConditions.elementToBeClickable(By.id("Create Account"))).click();

	   
	       
       signup= new Signup(driver);
       
}
	

	@Test(priority=1)
	public void Register_test(){
		
	
		
		 signup.setvalue("Abc", "Xyz", "7020135405", "uglobaldreamcatcher@gmail.com", "@Abc1234", "@Abc1234");
		 
		 signup.submitButton();
		
		
	}
	@AfterMethod
	public void quite() {
		driver.quit();
	}
	
}