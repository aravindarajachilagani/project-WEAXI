package intership;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Assert;
	import org.testng.annotations.*;

	import java.time.Duration;
	public class project {
		
	    WebDriver driver;

	    @BeforeClass
	    public void setUp() {
	        
	        driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.manage().window().maximize();
	        driver.get("https://app.wexa.ai/auth/login");
	    }

	    @Test(priority = 1)
	    public void testValidLogin() {
	        driver.findElement(By.linkText("Login")).click();
	        driver.findElement(By.id("email")).sendKeys("validuser@example.com");
	        driver.findElement(By.id("password")).sendKeys("ValidPassword123");
	        driver.findElement(By.id("loginBtn")).click();

	        // Assert dashboard is visible
	        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"), "Login Failed!");
	    }

	   @Test(priority = 2)
	    public void testInvalidLogin() {
	        driver.findElement(By.linkText("Login")).click();
	        driver.findElement(By.id("email")).sendKeys("validuser@example.com");
	        driver.findElement(By.id("password")).sendKeys("WrongPassword");
	        driver.findElement(By.id("loginBtn")).click();

	        WebElement errorMsg = driver.findElement(By.id("errorMessage"));
	        Assert.assertTrue(errorMsg.isDisplayed(), "Error message not displayed!");
	    }

	    @Test(priority = 3)
	    public void testNewUserRegistration() {
	        driver.findElement(By.linkText("Sign Up")).click();
	        driver.findElement(By.id("name")).sendKeys("Test User");
	        driver.findElement(By.id("email")).sendKeys("newuser" + System.currentTimeMillis() + "@example.com");
	        driver.findElement(By.id("password")).sendKeys("StrongPass123!");
	        driver.findElement(By.id("confirmPassword")).sendKeys("StrongPass123!");
	        driver.findElement(By.id("signupBtn")).click();

	        Assert.assertTrue(driver.getCurrentUrl().contains("welcome"), "Signup Failed!");
	    }

	    @Test(priority = 4)
	    public void testPasswordReset() {
	        driver.findElement(By.linkText("Login")).click();
	        driver.findElement(By.linkText("Forgot Password?")).click();
	        driver.findElement(By.id("resetEmail")).sendKeys("validuser@example.com");
	        driver.findElement(By.id("resetBtn")).click();

	        WebElement confirmationMsg = driver.findElement(By.id("confirmationMessage"));
	        Assert.assertTrue(confirmationMsg.isDisplayed(), "Password reset not triggered!");
	    }

	    @Test(priority = 1)
	    public void testInvalidEmailValidation() {
	    	driver.findElement(By.name("email")).sendKeys("aravindachilagani@gmail.com");
	    	driver.findElement(By.name("password")).sendKeys("Raja@1");
	    	driver.findElement(By.xpath("//button[normalize-space()='Log in']")).click();
	    	driver.findElement(By.xpath("//span[@class='flex h-full w-full items-center justify-center font-semibold text-base capitalize rounded text-text-inverse-default bg-input-stroke']")).click();
	    	driver.findElement(By.xpath("//div[@class='relative flex select-none text-text-inverse-default/100 rounded-sm outline-none transition-colors data-[disabled]:pointer-events-none data-[disabled]:opacity-50 items-center gap-2 p-4 m-0 text-sm font-medium cursor-pointer focus:bg-surface-interactive-secondary']")).click();


	        WebElement emailError = 	driver.findElement(By.name("emailError"));
	   //     WebElement passwordError = driver.findElement(By.id("passwordError"));

	        Assert.assertTrue(emailError.isDisplayed(), "Email validation failed!");
	       // Assert.assertTrue(passwordError.isDisplayed(), "Password validation failed!");
	    }

    @Test(priority = 6)
	    public void testUIResponsiveness() {
	        // Resize window to mobile view
	        driver.manage().window().setSize(new org.openqa.selenium.Dimension(375, 812));
	        WebElement menu = driver.findElement(By.id("mobileMenu"));
	        Assert.assertTrue(menu.isDisplayed(), "Mobile menu not visible!");

	        // Resize back to desktop
	        driver.manage().window().maximize();
	    }

	    @AfterClass
	    public void tearDown() {
	        driver.quit();
	    }
	}

