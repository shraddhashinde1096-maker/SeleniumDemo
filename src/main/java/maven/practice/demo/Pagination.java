package maven.practice.demo;

import java.util.List;
import java.util.stream.Collectors;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Pagination {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers"); 
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//tr/th[1]")).click();
        List <String> value;
       // int i =0;
        do {
        List <WebElement> vegi = driver.findElements(By .xpath("//tr/td[1]"));
        
       value = vegi.stream().map(s -> s.getText()).filter(s -> s.contains("Rice")).collect(Collectors.toList());
      if (value.size()==0) {
    	  
    	  driver.findElement(By.cssSelector("a[aria-label='Next']")).click();
    	  Thread.sleep(2000);
       }
      
      
        } while (value.size()==0);
       


	}

}
