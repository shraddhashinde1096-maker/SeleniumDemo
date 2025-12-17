package maven.practice.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class JavaAlert {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
//		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.id("name")).sendKeys("shraddha");
		driver.findElement(By.id("confirmbtn")).click();
		String msg = driver.switchTo().alert().getText();
		System.out.println(msg);

		driver.switchTo().alert().dismiss();
		Thread.sleep(5000);
		driver.findElement(By.id("name")).sendKeys("shraddha");

		driver.findElement(By.id("confirmbtn")).click();
		String mesg = driver.switchTo().alert().getText();
		System.out.println(mesg);
		driver.switchTo().alert().accept();
		driver.close();
		System.out.print("test is done");

	}

}
