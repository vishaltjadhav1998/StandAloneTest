package practice.selenium;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClass {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		Actions a = new Actions(driver);
		a.moveToElement(driver.findElement(By.id("nav-link-accountList"))).perform();
		WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
		a.keyDown(Keys.SHIFT).sendKeys(search, "aaa").keyUp(Keys.SHIFT).perform();
		a.contextClick().perform();
		
		
		
		

	}

}
