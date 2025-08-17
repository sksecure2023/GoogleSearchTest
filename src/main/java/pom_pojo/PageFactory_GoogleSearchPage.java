package pom_pojo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageFactory_GoogleSearchPage {
	
	WebDriver driver;
	
	public PageFactory_GoogleSearchPage(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "APjFqb")
	private WebElement search_input;
	
	@FindBy(xpath = "/html/body/div[2]/div[4]/form/div[1]/div[1]/div[2]/div[4]/div[2]/div[1]/div/ul/li/div/div[2]/div[1]/div[1]/span")
	private List<WebElement> search_list;

	public WebElement getSearch_input() {
		return search_input;
	}

	static WebElement element;
	public WebElement setSearch_list(String s) throws InterruptedException {
		//Thread.sleep(Duration.ofSeconds(3));
		
		for (WebElement webElement : search_list) {
			if(webElement.getText().equalsIgnoreCase(s)) {
				element = webElement;
			}
		}
		return element;
	}
	
	
	

}
