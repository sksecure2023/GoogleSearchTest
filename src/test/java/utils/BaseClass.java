package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	public static WebDriver driver;
	
	public static void launchBrowser(String url) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
//		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
	}
	
	public static void closeBrower() {
		driver.quit();
	}
	
	public static void closeWindow() {
		driver.close();
	}
	
	public static String readProperty(String data) throws IOException {
		
		FileInputStream ip = new FileInputStream(new File("src/test/resources/properties/data.properties"));
		Properties prop = new Properties();
		prop.load(ip);
		return prop.getProperty(data);
	}
	
	public static void baseDropDown(WebElement e, String text) {
		Select select = new Select(e);
		select.selectByVisibleText(text);
	}
	
}
