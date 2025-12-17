package maven.practice.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		//WebDriverManager.firefoxdriver().setup();
		WebDriver driver= new ChromeDriver();
        String url= "https://rahulshettyacademy.com/locatorspractice/";
        driver.get(url);
        driver.findElement(By.id("inputUsername")).sendKeys("shraddha");
        driver.findElement(By.name("inputPassword")).sendKeys("shraddhashinde");
        driver.findElement(By.className("signInBtn")).click();
    Thread.sleep(5000);
        String errormsg= driver.findElement(By.cssSelector("p.error")).getText();
        System.out.println(errormsg);
        //driver.close();
        driver.findElement(By.linkText("Forgot your password?")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("shraddha");
        driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("shraddha@gmail.com");
        driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("2555555544");
       Thread.sleep(5000);
        driver.findElement(By.className("reset-pwd-btn")).click();
        System.out.println(driver.findElement(By.xpath("//form/p")).getText());
        driver.findElement(By.className("go-to-login-btn")).click();
        driver.findElement(By.id("inputUsername")).sendKeys("shraddha");
        driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");
        Thread.sleep(5000);
        driver.findElement(By.className("signInBtn")).click();
        driver.close();

	}

}
