package build_001;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com_ShoppersStack.Login;
import com_ShoppersStack.Product;
import com_ShoppersStack.Profile;
import com_ShoppersStack.ShopCart;

public class Login_Test {
	
	WebDriver driver;
	Login login;
	Product add;
	Profile logout;
	ShopCart shop;
	@BeforeClass
	public void LoginPage_Test() throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://shoppersstack.com/");
		Thread.sleep(200);
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	        wait.until(ExpectedConditions.elementToBeClickable(By.id("loginBtn"))).click();
	       login = new Login(driver);   
	       
	       
	       login.setEmail("uglobaldreamcatcher@gmail.com","@Abc1234");
	       Thread.sleep(2000);
			login.submitlogin();
			add = new Product(driver);
		 logout = new Profile(driver);
		 shop = new ShopCart(driver);
	}

	@Test
	public void add_Test() throws InterruptedException {

	
		add.openMenCategory();
	//	driver.navigate().refresh();
		Thread.sleep(2000);

		add.addFirstProductToCart();
	//	Thread.sleep(2000);
		add.beautyP();
		Thread.sleep(2000);
		shop.cart();
		
    //  	add.addbeauty();
		
		// add.FirstProduct();
	}

	
	@AfterClass
	public void log() throws InterruptedException {
	
		logout.settingA("Manashri");
		Thread.sleep(2000);
		logout.saveProfile();
		Thread.sleep(2000);
		String popupMessage = logout.handleAlert(); // wait and click OK
		System.out.println("Popup Message: " + popupMessage);

		Assert.assertTrue(popupMessage.contains("Profile updated"), 
		         "Popup did not show success message!");      


		Thread.sleep(2000);
		logout.logout_app();
		
		driver.quit();
	
	}
}
	
	











/*		logout.gotoedit();
logout.updateFirstName("Abc");
	logout.saveProfile();
	Thread.sleep(2000); */
/*	
	@Test
	public void LogiEmail_Test()
	{
		login.setEmail("uglobaldreamcatcher@gmail.com","@Abc1234");
		login.submitlogin();
		driver.quit();
	}

	
	@AfterMethod
	public void drop() {
		driver.quit();
	} */


/*	@Test
public void addB_Test() {
	add.beautyP();
}
*/

