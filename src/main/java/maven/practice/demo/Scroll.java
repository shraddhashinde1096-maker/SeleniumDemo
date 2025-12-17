package maven.practice.demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Scroll {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,600)");
		Thread.sleep(2000);
		js.executeScript("document.querySelector('.tableFixHead').scrollBy(0,500)");
		
		List <WebElement> records= driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));   // here we need td which has index of 4.
		
		int sum=0;
		for(int i=0; i<records.size(); i++) {
			String text= records.get(i).getText();
			int value= Integer.parseInt(text);
			sum= sum+value;
		}
		System.out.println(sum);
		
	String val = driver.findElement(By.className("totalAmount")).getText().split(":")[1].trim();
		int totall= Integer.parseInt(val);
		Assert.assertEquals(sum,totall);
		System.out.println("Test is passed");
	}

}
