package maven.practice.demo;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SSLCertificate {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		//ChromeOptions options1 = new ChromeOptions();
		//options1.setAcceptInsecureCerts(true);
		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("excludeSwitches",
		     Arrays.asList("disable-popup-blocking"));
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(options);

		driver.get("https://expired.badssl.com/");
		System.out.print(driver.getTitle());
		
//driver.get("https://www.spicejet.com/");
		
		TakesScreenshot ts=  (TakesScreenshot) driver;
		File file= ts.getScreenshotAs(OutputType.FILE);
		//FileUtils.copyDirectory(file, "C:\\screenshots");
		FileUtils.copyFile(file, new File("C:\\screenshots\\mona.png"));
		
		
		
	}

}
