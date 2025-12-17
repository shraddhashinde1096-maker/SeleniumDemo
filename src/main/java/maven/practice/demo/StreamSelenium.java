package maven.practice.demo;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StreamSelenium {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers"); 
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//tr/th[1]")).click();
        List <WebElement> ori = driver.findElements(By.xpath("//tr/td[1]"));
        List <String> newlis = ori.stream().map(s -> s.getText()).collect(Collectors.toList());
        List <String> sortlist= newlis.stream().sorted().collect(Collectors.toList());
        Assert.assertEquals(newlis, sortlist);
        System.out.print("test is passed");
	}

}
