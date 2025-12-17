package maven.practice.demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dropdowns {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		// https://rahulshettyacademy.com/dropdownsPractise/
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		Select dropdwn = new Select(driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency")));
		dropdwn.selectByIndex(1);
		System.out.println(dropdwn.getFirstSelectedOption().getText());
		dropdwn.selectByValue("AED");
		System.out.println(dropdwn.getFirstSelectedOption().getText());
		dropdwn.selectByVisibleText("USD");
		System.out.println(dropdwn.getFirstSelectedOption().getText());

		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(2000);

		int i = 1;
		while (i < 5) {
			driver.findElement(By.id("hrefIncAdt")).click();
			i++;
		}
		driver.findElement(By.id("btnclosepaxoption")).click();
		// Dynamic dropdown
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		// Departure city
		driver.findElement(By.xpath("//a[@value='BLR']")).click();
		// Thread.sleep(2000);
		// Arrival city
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));
		w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//a[@value='MAA'])[2]")));
		driver.findElement(By.xpath("(//a[@value='MAA'])[2]")).click();
		driver.close();
	}

}
