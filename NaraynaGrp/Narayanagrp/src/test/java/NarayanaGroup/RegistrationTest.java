package NarayanaGroup;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

public class RegistrationTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/");
    }

    @DataProvider(name = "registrationData")
    public Object[][] registrationData() {
        return new Object[][]{
                {"Male", "Rohit", "Sharma", "rohitsharma", "rohit123@gmail.com", "Rohit@12345"},
                {"Female", "Muskan", "Patel", "muskanpatel", "muskan123@gmail.com",  "Muskan@12345"}
        };
    }

    @Test(dataProvider = "registrationData")
    public void registerUser(String gender, String firstName, String lastName, String username, String email,
                             String password) {

        // Navigate to Register Page
        driver.findElement(By.className("ico-register")).click();

        // Gender selection
        if (gender.equalsIgnoreCase("Male")) {
            driver.findElement(By.id("gender-male")).click();
        } else {
            driver.findElement(By.id("gender-female")).click();
        }

        // Fill registration details
        driver.findElement(By.id("FirstName")).sendKeys(firstName);
        driver.findElement(By.id("LastName")).sendKeys(lastName);
        driver.findElement(By.id("Email")).sendKeys(email);
        
        JavascriptExecutor scroll = (JavascriptExecutor)driver;
        scroll.executeScript("window.scrollTo(0,700);");

        // Password and Confirm Password
        driver.findElement(By.id("Password")).sendKeys(password);
        driver.findElement(By.id("ConfirmPassword")).sendKeys(password);

        // Register button
        driver.findElement(By.id("register-button")).click();

        // Assertion for success message
        WebElement successMsg = driver.findElement(By.cssSelector("[class='result']"));
        Assert.assertEquals(successMsg.getText(), "Your registration completed");

        System.out.println("Registration successful for user: " + firstName + " " + lastName);
    }
    @Test
    public void Login_Search() throws InterruptedException {
    	
    	//Wait for 3 seconds
    	Thread.sleep(3000);
    	
    	//Login first
    	driver.findElement(By.cssSelector("[class=\'ico-login\']")).click();
    	
    	//Wait for 5 seconds because it proceeding sometimes for security purpose
    	Thread.sleep(5000);
    	
    	// Scrolling
    	 JavascriptExecutor scroll = (JavascriptExecutor)driver;
         scroll.executeScript("window.scrollTo(0,300);");
         
         //Email
         driver.findElement(By.id("Email")).sendKeys("rohit123@gmail.com");
         
         //Password
         driver.findElement(By.id("Password")).sendKeys("Rohit@12345");
         
         // Wait for 3 seconds before clicking on login button
         Thread.sleep(3000);
         
         // Login Button
         driver.findElement(By.cssSelector("[class='button-1 login-button']")).click();
         
         //Wait for 3seconds
         Thread.sleep(10000);
         WebElement logoutLink = driver.findElement(By.className("ico-logout"));
         Assert.assertTrue(logoutLink.isDisplayed(), "Logout link is not visible — Login failed!");
         
         
         //Search Product
         driver.findElement(By.cssSelector("[id = 'small-searchterms']")).sendKeys("Apple MacBook Pro 13-inch");
         //Button
         driver.findElement(By.cssSelector("[class='button-1 search-box-button']")).click();
         
         //Assertion 
         WebElement productTitle = driver.findElement(By.xpath("//div[@class='product-name']/h1"));
         Assert.assertEquals(productTitle.getText(), "Apple MacBook Pro 13-inch", "Product page not opened!");
         
         
       //Navigate back
     	driver.navigate().back();
        	
    	
    }
    
    @Test
    public void Home() {
    	
    	//Using Action class
    	WebElement Computer = driver.findElement(By.xpath("(//*[@class=\'menu__item-toggle\'])[1]"));
    	Actions actionn = new Actions(driver);
    	actionn.moveToElement(Computer).build().perform();
    	
    	// click on noteBook
    	driver.findElement(By.xpath("(//*[@role=\'menuitem\'])[3]")).click();
    	
    	WebElement NoteBookAsser = driver.findElement(By.cssSelector("[class=\'page-title\']"));
    	Assert.assertEquals(NoteBookAsser.getText(), "Notebooks", "Notebooks page is not opened!");
    	
    	
    	//Add To Cart
    	
    	// Scrolling
    	 JavascriptExecutor scroll = (JavascriptExecutor)driver;
         scroll.executeScript("window.scrollTo(0,500);");
         
         driver.findElement(By.xpath("(//*[@class='button-2 product-box-add-to-cart-button'])[1]")).click();
         
         // Add to cart
         driver.findElement(By.cssSelector("[id=\'add-to-cart-button-4\']")).click();
         
         
         // Explicite Wait
         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
         WebElement successBar = wait.until(ExpectedConditions.visibilityOfElementLocated(
                 By.xpath("//div[@class='bar-notification success']")));
         
         
         //Assertion Message
         String successText = successBar.getText();
         Assert.assertTrue(successText.contains("The product has been added to your shopping cart"), "Product not added to cart!");

    	
    }
  
    
    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
