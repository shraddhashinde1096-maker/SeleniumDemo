package maven.practice.demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demoprac {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		//WebDriverManager.firefoxdriver().setup();
		WebDriver driver= new ChromeDriver();
        String url= "https://rahulshettyacademy.com/";
		driver.get(url);
		String title= driver.getTitle();
		System.out.println(title);
		String urladdrees= driver.getCurrentUrl();
		System.out.println(urladdrees);
		driver.close();
       // String url2= "https://rahulshettyacademy.com/locatorspractice/";

		
	}

}
