package maven.practice.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Locators2 {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		// WebDriverManager.firefoxdriver().setup();
		driver = new ChromeDriver();
		String url = "https://rahulshettyacademy.com/locatorspractice/";
		String Name = "shraddha";
		String pswrd = getPassword();
		Thread.sleep(3000);
		driver.get(url);
		driver.findElement(By.id("inputUsername")).sendKeys(Name);
		driver.findElement(By.name("inputPassword")).sendKeys(pswrd);
		driver.findElement(By.className("signInBtn")).click();
		Thread.sleep(8000);
		String msg = driver.findElement(By.cssSelector("div[class='login-container'] p")).getText();
		Assert.assertEquals(msg, "You are successfully logged in.");
		driver.findElement(By.xpath("//button[text()='Log Out']")).click();
		System.out.println("test is done");
		Thread.sleep(5000);
		driver.close();
	}

	public static String getPassword() throws InterruptedException {

		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys("shraddha");
		driver.findElement(By.name("inputPassword")).sendKeys("shraddhashinde");
		driver.findElement(By.className("signInBtn")).click();
		Thread.sleep(5000);
		String errormsg = driver.findElement(By.cssSelector("p.error")).getText();
		System.out.println(errormsg);
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("shraddha");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("shraddha@gmail.com");
		driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("2555555544");
		Thread.sleep(5000);
		driver.findElement(By.className("reset-pwd-btn")).click();
		String message = driver.findElement(By.xpath("//form/p")).getText();
		String[] pw = message.split("'");

		String[] password1 = pw[1].split("'");
		String password = password1[0];
		return password;
	}

}
