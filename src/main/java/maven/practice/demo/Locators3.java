package maven.practice.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Locators3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		//WebDriverManager.firefoxdriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		String name= driver.findElement(By.xpath("//header/div/button[1]/following-sibling::button[1]")).getText();
		System.out.print(name);
		driver.close();
		
		driver.navigate().to("https://rahulshettyacademy.com");
		driver.get("http://google.com");
		driver.navigate().back();
		driver.navigate().forward();

	}

}
