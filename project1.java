package intership;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class project1 {

    WebDriver driver;

    @BeforeClass
    public void setUp() throws InterruptedException {
   
    	
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://app.wexa.ai/auth/login");
        Thread.sleep(3000);
    }

    
   @Test(priority = 1)
    public void testNewUserRegistration() {
    	driver.findElement(By.xpath("//a[normalize-space()='Sign up']")).click();
    	driver.findElement(By.xpath("//input[@id='«r3»-form-item']")).sendKeys("akhilachilagani@gmail.com");
   	driver.findElement(By.xpath("//input[@id='«r4»-form-item']")).sendKeys("Ram@1234");
    	
    	
    	driver.findElement(By.xpath("//button[@id='«r5»-form-item']")).click();
    	driver.findElement(By.xpath("//button[normalize-space()='Create account']")).click();

    	
       
    }
    
   @Test(priority = 2)
    public void testValidLogin() 
    {
    	driver.findElement(By.xpath("//a[normalize-space()='Log in']")).click();
    	driver.findElement(By.name("email")).sendKeys("aravindarajachilagani@gmail.com");
    	driver.findElement(By.name("password")).sendKeys("Raja@123");
    	driver.findElement(By.xpath("//button[normalize-space()='Log in']")).click();
    	driver.findElement(By.xpath("//span[@class='flex h-full w-full items-center justify-center font-semibold text-base capitalize rounded text-text-inverse-default bg-input-stroke']")).click();
    	driver.findElement(By.xpath("//div[@class='relative flex select-none text-text-inverse-default/100 rounded-sm outline-none transition-colors data-[disabled]:pointer-events-none data-[disabled]:opacity-50 items-center gap-2 p-4 m-0 text-sm font-medium cursor-pointer focus:bg-surface-interactive-secondary']")).click();
    	
    }

   @Test(priority = 3)
    public void testInvalidLogin() {
    
    	driver.findElement(By.name("email")).sendKeys("abcdef@example.com");
    	driver.findElement(By.name("password")) .sendKeys("Password");
    	driver.findElement(By.xpath("//button[normalize-space()='Log in']")).click();
    }
   
  
       @Test(priority = 4)
	    public void testPasswordReset() 
     {
    	 driver.findElement(By.xpath("//a[normalize-space()='Forgot Password?']")).click();
    	 driver.findElement(By.name("email")).sendKeys("aravindachilagani@gmail.com");
    	 driver.findElement(By.xpath("//button[normalize-space()='Reset Password']")).click();

	    }
    
	    
 /*  @Test(priority = 5)
	    public void testInvalidEmailValidation() throws InterruptedException
	    {
	    	driver.findElement(By.name("email")).sendKeys("abcdi@gmail.com");
	    	driver.findElement(By.name("password")).sendKeys("Ra@123");
	    	driver.findElement(By.xpath("//button[normalize-space()='Log in']")).click();
	    	driver.findElement(By.xpath("//span[@class='flex h-full w-full items-center justify-center font-semibold text-base capitalize rounded text-text-inverse-default bg-input-stroke']")).click();
	    	driver.findElement(By.xpath("//div[@class='relative flex select-none text-text-inverse-default/100 rounded-sm outline-none transition-colors data-[disabled]:pointer-events-none data-[disabled]:opacity-50 items-center gap-2 p-4 m-0 text-sm font-medium cursor-pointer focus:bg-surface-interactive-secondary']")).click();
	    
	    	WebElement errorMsg = driver.findElement(By.xpath("//ol[@dir='ltr']//li"));
	  
	     Assert.assertEquals(driver.getTitle(),"User not Found" );
	    }
	   
	  	@Test(priority = 6)
		    public void testInvalidpasswordValidation()
		    {
		    	driver.findElement(By.name("email")).sendKeys("aravindarajachilagani@gmail.com");
		    	driver.findElement(By.name("password")).sendKeys("Raja@13");                         
		    	driver.findElement(By.xpath("//button[normalize-space()='Log in']")).click();
		    	driver.findElement(By.xpath("//span[@class='flex h-full w-full items-center justify-center font-semibold text-base capitalize rounded text-text-inverse-default bg-input-stroke']")).click();
		    	driver.findElement(By.xpath("//div[@class='relative flex select-none text-text-inverse-default/100 rounded-sm outline-none transition-colors data-[disabled]:pointer-events-none data-[disabled]:opacity-50 items-center gap-2 p-4 m-0 text-sm font-medium cursor-pointer focus:bg-surface-interactive-secondary']")).click();
		    
		    
		    
		    	Assert.assertEquals("login","invaild credential");
		    	System.out.println("invaild credential");
		    	
		    	
	   }
	*/
       
  @AfterClass
    public void tearDown() {
        driver.quit();
    }
   
}
