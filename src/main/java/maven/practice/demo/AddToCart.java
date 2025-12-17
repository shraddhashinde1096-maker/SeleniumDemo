package maven.practice.demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AddToCart {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		List<WebElement> list = driver.findElements(By.className("product-name"));

		for (int i = 0; i <= list.size(); i++) {
			if (list.get(i).getText().equalsIgnoreCase("Cucumber - 1 Kg")) {
				for (int j = 0; j < 1; j++) {
					driver.findElements(By.className("increment")).get(i).click();
				}
				driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click();
				break;
			}

		}
		driver.findElement(By.className("cart-icon")).click();
		Thread.sleep(2500);
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		Thread.sleep(2500);

		driver.findElement(By.xpath("//button[text()='Place Order']")).click();

		WebElement selection = driver.findElement(By.xpath("//div/select"));
		Select dropdowm = new Select(selection);
		dropdowm.selectByValue("Angola");
		driver.findElement(By.cssSelector(".chkAgree")).click();
		Thread.sleep(2500);

		driver.findElement(By.xpath("//button[text()='Proceed']")).click();
		
	}

}
