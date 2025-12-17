package maven.practice.demo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Calender {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
//https://rahulshettyacademy.com/seleniumPractise/

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		String month = "December";
		// String day = "14";
		String year = "2027";

		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.manage().window().maximize();
		driver.findElement(By.name("year")).click();
		driver.findElement(By.className("react-calendar__navigation__label")).click();
		driver.findElement(By.cssSelector("button.react-calendar__navigation__label")).click();
		Thread.sleep(3000);

		List<WebElement> yr = driver
				.findElements(By.cssSelector("button.react-calendar__tile.react-calendar__decade-view__years__year"));
		for (int j = 1; j <= yr.size(); j++) {
			// WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(3));
			// w.until(ExpectedConditions.visibilityOfElementLocated(yr.get(j))

			if (yr.get(j).getText().equalsIgnoreCase(year)) {
				yr.get(j).click();
				break;
			}
		}

		List<WebElement> mnth = driver.findElements(By.tagName("abbr"));
		System.out.print(mnth.size());
//Thread.sleep(2000);

		for (int i = 0; i <= mnth.size(); i++) {
			WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(3));
			w.until(ExpectedConditions.visibilityOf(mnth.get(i)));
			if (mnth.get(i).getText().equalsIgnoreCase(month)) {
				mnth.get(i).click();
				System.out.println("test is done");
				break;
			}

		}
		Thread.sleep(2000);

		driver.findElement(By.xpath("//abbr[@aria-label='December 14, 2027']")).click();
		// System.out.print(dy.size());
		Thread.sleep(2000);
		System.out.println("test is done");

		WebElement date = driver.findElement(By.className("react-date-picker__inputGroup"));
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(3));
		w.until(ExpectedConditions.visibilityOf(date));

		String dt = driver.findElement(By.xpath("//div[@class='react-date-picker__inputGroup']/input[1]"))
				.getAttribute("value");
		System.out.print(dt);
	}

}
