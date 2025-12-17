package maven.practice.demo;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RelativeLocators {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/angularpractice/");
        driver.manage().window().maximize();
        driver.switchTo().newWindow(WindowType.TAB);
        Set<String> windowids= driver.getWindowHandles();
        
        Iterator <String> it = windowids.iterator();
        String parentwindow= it.next();
        String childwiindow= it.next();
        driver.switchTo().window(childwiindow).get("https://rahulshettyacademy.com/");
        String name = driver.findElements(By.xpath("//div[@class='upper-box']/h2")).get(0).getText();
        System.out.print(name);
        driver.switchTo().window(parentwindow);
        driver.findElement(By.name("name")).sendKeys(name);
        File file = driver.findElement(By.name("name")).getScreenshotAs(OutputType.FILE);

        FileUtils.copyDirectory(file, new File("wenelement.png"));

	}

}
