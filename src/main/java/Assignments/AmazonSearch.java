package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonSearch {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();

//		driver.findElement(By.name("field-keywords")).sendKeys("macbook");
//		Thread.sleep(4000);
//
//		List<WebElement> suggestList = driver
//				.findElements(By.xpath("//div[@class='left-pane-results-container']//div[@class='s-suggestion s-suggestion-ellipsis-direction']/span"));
//		System.out.println(suggestList.size());
//		for (WebElement e : suggestList) {
//			String text = e.getText();
//			System.out.println("Total no .of  suggestion lists is:" + text);
//			if (text.contains("pro m4")) {
//			e.click();
//			break;
//		}
//
//	}
		
		By searchLocator=By.name("field-keywords");
		By suggestLocator=By.xpath("//div[@class='left-pane-results-container']//div[@class='s-suggestion s-suggestion-ellipsis-direction']/span");
		
		doSearch(searchLocator, "macbook", suggestLocator, "pro m4");
	}
	
	

	public static void doSearch(By serachLocator, String searchKey, By suggestLocator, String suggestvalue)
			throws InterruptedException {
		driver.findElement(serachLocator).sendKeys(searchKey);
		Thread.sleep(4000);
		List<WebElement> suggList = driver.findElements(suggestLocator);
		System.out.println(suggList.size());
		for (WebElement e : suggList) {
			String text = e.getText();
			System.out.println(text);
			if (text.contains(suggestvalue)) {
				e.click();
				break;
			}
		}

	}

}
