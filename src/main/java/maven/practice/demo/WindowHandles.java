package maven.practice.demo;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowHandles {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/#");
		driver.manage().window().maximize();
		driver.findElement(By.className("blinkingText")).click();
		//switch the handle from parent to child window 
		Set <String> window= driver.getWindowHandles();
		Iterator<String> it = window.iterator();
		String parentid= it.next();
		String childid = it.next();
		driver.switchTo().window(childid);
		driver.findElement(By.cssSelector(".im-para.red")).getText();
		String text = driver.findElement(By.cssSelector(".im-para.red")).getText().split("at")[1].trim().split(" ")[0]; //mentor@rahulshettyacademy.com	
		System.out.print(text);
		driver.switchTo().window(parentid);
		driver.quit();
	}

}
