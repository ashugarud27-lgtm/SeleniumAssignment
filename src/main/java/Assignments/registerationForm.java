package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class registerationForm {
	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		By firstName = By.id("input-firstname");
		By lastName = By.name("lastname");
		By email = By.id("input-email");
		By telePhone = By.cssSelector("#input-telephone");
		By password = By.id("input-password");
		By cnfmPwd = By.name("confirm");
		By pvcyPolicy = By.name("agree");
		By loginBtn = By.xpath("//*[@id=\"content\"]/form/div/div/input[2]");
		By PageHeader = By.tagName("h1");
		
		doSendKeys(firstName, "Ashwini");
		doSendKeys(lastName, "Garud");
		doSendKeys(email, "as3hugarud1@gmail.com");
		doSendKeys(telePhone, "87699999999");
		doSendKeys(password, "ashu@123");
		doSendKeys(cnfmPwd, "ashu@123");
		doClick(pvcyPolicy);
		doClick(loginBtn);
		
		String header=doElementGetText(PageHeader);
		if(header.equals("Your Account Has Been Created!")) {
			System.out.println("page header"+"is equal to " +header);
		}
		else {
			System.out.println("page header"+"is not equal to " +header);
		}

	}

	public static String doElementGetText(By locator) {
		return getElement(locator).getText();
	}

	public static void doSendKeys(By locator, String value) {
		getElement(locator).sendKeys(value);
	}

	public static void doClick(By locator) {
		getElement(locator).click();
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
