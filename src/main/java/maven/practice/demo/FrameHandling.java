package maven.practice.demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FrameHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
		System.out.println(driver.findElements(By.tagName("iframe")).size());
		driver.switchTo().frame(driver.findElement(By.className("demo-frame")));
		String drag= driver.findElement(By.id("draggable")).getText();
		String drop= driver.findElement(By.id("droppable")).getText();
		System.out.print(drag + drop);
		Actions a= new Actions(driver);
		a.dragAndDrop(driver.findElement(By.id("draggable")), driver.findElement(By.id("droppable"))).build().perform();
		//driver.close();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();

		List <WebElement> links = driver.findElements(By.tagName("a"));
		
		for(int i=0; i<links.size(); i++) {
			Actions ab = new Actions (driver);
			ab.moveToElement(links.get(i)).keyDown(Keys.CONTROL).click().keyUp(Keys.CONTROL).build().perform();
			System.out.println(links.get(i).getText());
		}
		
		
	}

}
