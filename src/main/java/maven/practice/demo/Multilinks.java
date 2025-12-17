package maven.practice.demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Multilinks {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
//https://rahulshettyacademy.com/loginpagePractise/#
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();

		List <WebElement> links = driver.findElements(By.tagName("a"));
		for(WebElement e:links) {
			Actions ab = new Actions (driver);
			ab.moveToElement(e).keyDown(Keys.CONTROL).click().keyUp(Keys.CONTROL).build().perform();
			System.out.println(e.getText());
			Thread.sleep(2000);
		}
		

	}

}
