package maven.practice.demo;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DynamicDropDwn {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeOptions options= new ChromeOptions();
		options.addArguments("--disable-notifications");
		
		WebDriver driver= new ChromeDriver(options);
		//driver.manage().timeouts().implicitlyWait(8, TimeUnit.SECONDS);
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        driver.findElement(By.id("autosuggest")).sendKeys("ind");
        Thread.sleep(3000);
        List <WebElement> optionns= driver.findElements(By.cssSelector(".ui-corner-all"));
        
        for(WebElement option: optionns) {
        	if (option.getText().equalsIgnoreCase("India"))
        			{
        		option.click();
        		break;
        	}
        }
        Thread.sleep(5000);

        driver.get("https://www.spicejet.com/");
        Thread.sleep(8000);
      
        System.out.print(driver.findElement(By.xpath("//circle[@cx='9']")).getText());
        
	}

}
