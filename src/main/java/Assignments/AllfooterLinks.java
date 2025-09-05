package Assignments;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import seleniumsessions.ElementUtil;

public class AllfooterLinks {
	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		By footerlinks = By.xpath("//footer//a");

		List<WebElement> footerlinkslist = driver.findElements(footerlinks);

		ElementUtil eleutil = new ElementUtil(driver);
		int footerlinkcount = eleutil.getElementscount(footerlinks);
		System.out.println(footerlinkcount);
		
		
		//checkpoint
		if(footerlinkcount==16) {
			System.out.println("footer all links are available");
		}
		else {
			System.out.println("footer all links are not  available");
		}
		
		List<String> Footertextlinks=eleutil.getElementTextList(footerlinks);
		System.out.println(Footertextlinks);
		
		if(Footertextlinks.containsAll(Arrays.asList("Brands","Affiliate","My Account"))) {
			System.out.println("import links is available");
		}
		
		
	}

}
